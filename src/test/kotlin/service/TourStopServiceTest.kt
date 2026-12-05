package service

import model.Tour
import model.Venue
import model.TourStop
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class TourStopServiceTest {

    private lateinit var tourService: TourService
    private lateinit var venueService: VenueService
    private lateinit var tourStopService: TourStopService

    private lateinit var erasTour: Tour
    private lateinit var divideTour: Tour
    private lateinit var avivaStadium: Venue
    private lateinit var crokePark: Venue

    @BeforeEach
    fun setup() {
        tourService = TourService()
        venueService = VenueService()

        tourStopService = TourStopService(
            tourService,
            venueService
        )

        erasTour = Tour(
            0, "The Eras Tour", "Taylor Swift",
            "Pop", 2024, false
        )

        divideTour = Tour(
            0, "Divide Tour", "Ed Sheeran",
            "Pop", 2019, false
        )

        avivaStadium = Venue(
            0, "Aviva Stadium", "Ireland", "Dublin",
            592713, 51700, 100000.0
        )

        crokePark = Venue(
            0, "Croke Park", "Ireland", "Dublin",
            592713, 82300, 150000.0
        )

        tourService.addTour(erasTour)
        tourService.addTour(divideTour)

        venueService.addVenue(avivaStadium)
        venueService.addVenue(crokePark)
    }

    @Test
    fun `adding a valid tour stop returns true`() {
        val stop = TourStop(
            erasTour.id, avivaStadium.id, 50000, 100.0
        )

        assertTrue(tourStopService.addTourStop(stop))
        assertEquals(1, tourStopService.numberOfTourStops())
    }

    @Test
    fun `one tour can visit multiple venues`() {
        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    erasTour.id, avivaStadium.id,
                    50000, 100.0
                )
            )
        )

        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    erasTour.id, crokePark.id,
                    80000, 120.0
                )
            )
        )

        assertEquals(
            2,
            tourStopService.getStopsForTour(erasTour.id).size
        )
    }

    @Test
    fun `one venue can host multiple tours`() {
        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    erasTour.id, avivaStadium.id,
                    50000, 100.0
                )
            )
        )

        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    divideTour.id, avivaStadium.id,
                    45000, 90.0
                )
            )
        )

        assertEquals(
            2,
            tourStopService.getStopsForVenue(avivaStadium.id).size
        )
    }
}