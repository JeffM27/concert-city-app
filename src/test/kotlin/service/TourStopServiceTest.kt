package service

import model.Tour
import model.TourStop
import model.Venue
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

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

        tourStopService =
            TourStopService(
                tourService,
                venueService,
            )

        erasTour =
            Tour(
                0,
                "The Eras Tour",
                "Taylor Swift",
                "Pop",
                2024,
                false,
            )

        divideTour =
            Tour(
                0,
                "Divide Tour",
                "Ed Sheeran",
                "Pop",
                2019,
                false,
            )

        avivaStadium =
            Venue(
                0,
                "Aviva Stadium",
                "Ireland",
                "Dublin",
                592713,
                51700,
                100000.0,
            )

        crokePark =
            Venue(
                0,
                "Croke Park",
                "Ireland",
                "Dublin",
                592713,
                82300,
                150000.0,
            )

        tourService.addTour(erasTour)
        tourService.addTour(divideTour)

        venueService.addVenue(avivaStadium)
        venueService.addVenue(crokePark)
    }

    @Test
    fun `adding a valid tour stop returns true`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                50000,
                100.0,
            )

        assertTrue(tourStopService.addTourStop(stop))
        assertEquals(1, tourStopService.numberOfTourStops())
    }

    @Test
    fun `one tour can visit multiple venues`() {
        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    erasTour.id,
                    avivaStadium.id,
                    50000,
                    100.0,
                ),
            ),
        )

        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    erasTour.id,
                    crokePark.id,
                    80000,
                    120.0,
                ),
            ),
        )

        assertEquals(
            2,
            tourStopService.getStopsForTour(erasTour.id).size,
        )
    }

    @Test
    fun `one venue can host multiple tours`() {
        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    erasTour.id,
                    avivaStadium.id,
                    50000,
                    100.0,
                ),
            ),
        )

        assertTrue(
            tourStopService.addTourStop(
                TourStop(
                    divideTour.id,
                    avivaStadium.id,
                    45000,
                    90.0,
                ),
            ),
        )

        assertEquals(
            2,
            tourStopService.getStopsForVenue(avivaStadium.id).size,
        )
    }

    @Test
    fun `cannot add a stop with an invalid tour ID`() {
        val stop =
            TourStop(
                999,
                avivaStadium.id,
                1000,
                50.0,
            )

        assertFalse(tourStopService.addTourStop(stop))
        assertEquals(0, tourStopService.numberOfTourStops())
    }

    @Test
    fun `cannot add a stop with an invalid venue ID`() {
        val stop =
            TourStop(
                erasTour.id,
                999,
                1000,
                50.0,
            )

        assertFalse(tourStopService.addTourStop(stop))
    }

    @Test
    fun `cannot add a duplicate tour stop`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                1000,
                50.0,
            )

        assertTrue(tourStopService.addTourStop(stop))
        assertFalse(tourStopService.addTourStop(stop.copy()))
        assertEquals(1, tourStopService.numberOfTourStops())
    }

    @Test
    fun `tickets sold cannot exceed venue capacity`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                avivaStadium.capacity + 1,
                50.0,
            )

        assertFalse(tourStopService.addTourStop(stop))
    }

    @Test
    fun `tickets sold cannot be negative`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                -1,
                50.0,
            )

        assertFalse(tourStopService.addTourStop(stop))
    }

    @Test
    fun `ticket price cannot be negative`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                1000,
                -50.0,
            )

        assertFalse(tourStopService.addTourStop(stop))
    }

    @Test
    fun `ticket price must be finite`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                1000,
                Double.NaN,
            )

        assertFalse(tourStopService.addTourStop(stop))
        assertFalse(
            tourStopService.addTourStop(
                stop.copy(ticketPrice = Double.POSITIVE_INFINITY),
            ),
        )
    }

    @Test
    fun `tickets sold can equal venue capacity`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                avivaStadium.capacity,
                50.0,
            )

        assertTrue(tourStopService.addTourStop(stop))
    }

    @Test
    fun `zero ticket sales and free tickets are accepted`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                0,
                0.0,
            )

        assertTrue(tourStopService.addTourStop(stop))
    }

    @Test
    fun `updating a valid tour stop returns true`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 1000, 50.0),
        )

        assertTrue(
            tourStopService.updateTourStop(
                erasTour.id,
                avivaStadium.id,
                2000,
                75.0,
            ),
        )

        val updated =
            tourStopService.findTourStop(
                erasTour.id,
                avivaStadium.id,
            )

        assertEquals(2000, updated?.ticketsSold)
        assertEquals(75.0, updated?.ticketPrice)
    }

    @Test
    fun `updating a nonexistent tour stop returns false`() {
        assertFalse(
            tourStopService.updateTourStop(
                erasTour.id,
                avivaStadium.id,
                2000,
                75.0,
            ),
        )
    }

    @Test
    fun `cannot update tickets sold beyond venue capacity`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                1000,
                50.0,
            )

        tourStopService.addTourStop(stop)

        assertFalse(
            tourStopService.updateTourStop(
                erasTour.id,
                avivaStadium.id,
                avivaStadium.capacity + 1,
                75.0,
            ),
        )

        assertEquals(1000, stop.ticketsSold)
        assertEquals(50.0, stop.ticketPrice)
    }

    @Test
    fun `cannot update a ticket price to a negative value`() {
        val stop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                1000,
                50.0,
            )

        tourStopService.addTourStop(stop)

        assertFalse(
            tourStopService.updateTourStop(
                erasTour.id,
                avivaStadium.id,
                2000,
                -1.0,
            ),
        )

        assertEquals(1000, stop.ticketsSold)
        assertEquals(50.0, stop.ticketPrice)
    }

    @Test
    fun `deleting a tour stop preserves the tour and venue`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 1000, 50.0),
        )

        assertTrue(
            tourStopService.deleteTourStop(
                erasTour.id,
                avivaStadium.id,
            ),
        )

        assertEquals(0, tourStopService.numberOfTourStops())
        assertNotNull(tourService.findTourById(erasTour.id))
        assertNotNull(venueService.findVenueById(avivaStadium.id))
    }

    @Test
    fun `deleting a nonexistent tour stop returns false`() {
        assertFalse(
            tourStopService.deleteTourStop(
                erasTour.id,
                avivaStadium.id,
            ),
        )
    }

    @Test
    fun `deleting stops for a tour preserves other tour stops`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 1000, 50.0),
        )

        tourStopService.addTourStop(
            TourStop(erasTour.id, crokePark.id, 1000, 50.0),
        )

        tourStopService.addTourStop(
            TourStop(divideTour.id, avivaStadium.id, 1000, 50.0),
        )

        assertTrue(
            tourStopService.deleteStopsForTour(erasTour.id),
        )

        assertTrue(
            tourStopService.getStopsForTour(erasTour.id).isEmpty(),
        )

        assertEquals(1, tourStopService.numberOfTourStops())

        assertNotNull(
            tourStopService.findTourStop(
                divideTour.id,
                avivaStadium.id,
            ),
        )
    }

    @Test
    fun `deleting stops for a venue preserves other venue stops`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 1000, 50.0),
        )

        tourStopService.addTourStop(
            TourStop(divideTour.id, avivaStadium.id, 1000, 50.0),
        )

        tourStopService.addTourStop(
            TourStop(erasTour.id, crokePark.id, 1000, 50.0),
        )

        assertTrue(
            tourStopService.deleteStopsForVenue(avivaStadium.id),
        )

        assertTrue(
            tourStopService.getStopsForVenue(avivaStadium.id).isEmpty(),
        )

        assertEquals(1, tourStopService.numberOfTourStops())

        assertNotNull(
            tourStopService.findTourStop(
                erasTour.id,
                crokePark.id,
            ),
        )
    }

    @Test
    fun `cannot reduce capacity below existing ticket sales`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 40000, 50.0),
        )

        assertFalse(
            tourStopService.canUpdateVenueCapacity(
                avivaStadium.id,
                30000,
            ),
        )
    }

    @Test
    fun `can reduce capacity to match existing ticket sales`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 40000, 50.0),
        )

        assertTrue(
            tourStopService.canUpdateVenueCapacity(
                avivaStadium.id,
                40000,
            ),
        )
    }

    @Test
    fun `can change capacity when a venue has no stops`() {
        assertTrue(
            tourStopService.canUpdateVenueCapacity(
                avivaStadium.id,
                20000,
            ),
        )
    }

    @Test
    fun `capacity must accommodate every tour stop`() {
        tourStopService.addTourStop(
            TourStop(erasTour.id, avivaStadium.id, 40000, 50.0),
        )

        tourStopService.addTourStop(
            TourStop(divideTour.id, avivaStadium.id, 50000, 50.0),
        )

        assertFalse(
            tourStopService.canUpdateVenueCapacity(
                avivaStadium.id,
                45000,
            ),
        )

        assertTrue(
            tourStopService.canUpdateVenueCapacity(
                avivaStadium.id,
                50000,
            ),
        )
    }
}
