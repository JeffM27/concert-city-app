package service

import model.Tour
import model.TourStop
import model.Venue
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import persistence.XMLSerializer
import java.io.File

class PersistenceTest {
    @TempDir
    lateinit var tempDir: File

    @Test
    fun `tours can be saved and loaded`() {
        val serializer = XMLSerializer(File(tempDir, "tours.xml"))
        val originalService = TourService(serializer)

        val tour = Tour(0, "The Eras Tour", "Taylor Swift", "Pop", 2024, false)

        originalService.addTour(tour)
        originalService.store()

        val loadedService = TourService(serializer)
        loadedService.load()

        assertEquals(1, loadedService.numberOfTours())
        assertEquals(tour, loadedService.findTourById(tour.id))
    }

    @Test
    fun `venues can be saved and loaded`() {
        val serializer = XMLSerializer(File(tempDir, "venues.xml"))
        val originalService = VenueService(serializer)

        val venue = Venue(0, "Aviva Stadium", "Ireland", "Dublin", 592713, 51700, 100000.0)

        originalService.addVenue(venue)
        originalService.store()

        val loadedService = VenueService(serializer)
        loadedService.load()

        assertEquals(1, loadedService.numberOfVenues())
        assertEquals(venue, loadedService.findVenueById(venue.id))
    }

    @Test
    fun `tour IDs remain unique after loading`() {
        val serializer = XMLSerializer(File(tempDir, "tours.xml"))
        val originalService = TourService(serializer)

        originalService.addTour(Tour(0, "Tour One", "Artist One", "Pop", 2024, false))
        originalService.addTour(Tour(0, "Tour Two", "Artist Two", "Rock", 2025, false))
        originalService.store()

        val loadedService = TourService(serializer)
        loadedService.load()

        val newTour = Tour(0, "Tour Three", "Artist Three", "Pop", 2026, true)
        loadedService.addTour(newTour)

        assertEquals(2, newTour.id)
        assertEquals(3, loadedService.numberOfTours())
    }

    @Test
    fun `venue IDs remain unique after loading`() {
        val serializer = XMLSerializer(File(tempDir, "venues.xml"))
        val originalService = VenueService(serializer)

        originalService.addVenue(Venue(0, "Venue One", "Ireland", "Dublin", 592713, 50000, 100000.0))
        originalService.addVenue(Venue(0, "Venue Two", "Ireland", "Cork", 222000, 30000, 75000.0))
        originalService.store()

        val loadedService = VenueService(serializer)
        loadedService.load()

        val newVenue = Venue(0, "Venue Three", "Ireland", "Waterford", 60000, 10000, 25000.0)
        loadedService.addVenue(newVenue)

        assertEquals(2, newVenue.id)
        assertEquals(3, loadedService.numberOfVenues())
    }

    @Test
    fun `empty tour collection can be saved and loaded`() {
        val serializer = XMLSerializer(File(tempDir, "tours.xml"))

        val originalService = TourService(serializer)
        originalService.store()

        val loadedService = TourService(serializer)
        loadedService.load()

        assertEquals(0, loadedService.numberOfTours())
    }

    @Test
    fun `empty venue collection can be saved and loaded`() {
        val serializer = XMLSerializer(File(tempDir, "venues.xml"))

        val originalService = VenueService(serializer)
        originalService.store()

        val loadedService = VenueService(serializer)
        loadedService.load()

        assertEquals(0, loadedService.numberOfVenues())
    }

    @Test
    fun `tour stops and relationships can be saved and loaded`() {
        val tourSerializer = XMLSerializer(File(tempDir, "tours.xml"))
        val venueSerializer = XMLSerializer(File(tempDir, "venues.xml"))
        val stopSerializer = XMLSerializer(File(tempDir, "tourstops.xml"))

        val tourService = TourService(tourSerializer)
        val venueService = VenueService(venueSerializer)
        val tourStopService =
            TourStopService(
                tourService,
                venueService,
                stopSerializer,
            )

        val tour = Tour(0, "The Eras Tour", "Taylor Swift", "Pop", 2024, false)
        val venue = Venue(0, "Aviva Stadium", "Ireland", "Dublin", 592713, 51700, 100000.0)

        tourService.addTour(tour)
        venueService.addVenue(venue)

        val stop = TourStop(tour.id, venue.id, 50000, 100.0)
        assertTrue(tourStopService.addTourStop(stop))

        tourService.store()
        venueService.store()
        tourStopService.store()

        val loadedTours = TourService(tourSerializer)
        val loadedVenues = VenueService(venueSerializer)
        val loadedStops =
            TourStopService(
                loadedTours,
                loadedVenues,
                stopSerializer,
            )

        loadedTours.load()
        loadedVenues.load()
        loadedStops.load()

        assertEquals(1, loadedStops.numberOfTourStops())
        assertEquals(stop, loadedStops.findTourStop(tour.id, venue.id))
        assertEquals(tour, loadedTours.findTourById(tour.id))
        assertEquals(venue, loadedVenues.findVenueById(venue.id))
    }

    @Test
    fun `invalid relationships are not restored`() {
        val serializer = XMLSerializer(File(tempDir, "tourstops.xml"))

        serializer.write(
            arrayListOf(TourStop(999, 999, 100, 50.0)),
        )

        val tourStopService =
            TourStopService(
                TourService(),
                VenueService(),
                serializer,
            )

        tourStopService.load()

        assertEquals(0, tourStopService.numberOfTourStops())
    }
}
