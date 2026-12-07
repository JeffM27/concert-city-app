package service

import model.Tour
import model.TourStop
import model.Venue
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ReportServiceTest {
    private lateinit var tourService: TourService
    private lateinit var venueService: VenueService
    private lateinit var tourStopService: TourStopService
    private lateinit var reportService: ReportService

    private lateinit var erasTour: Tour
    private lateinit var avivaStadium: Venue
    private lateinit var crokePark: Venue
    private lateinit var avivaStop: TourStop
    private lateinit var crokeParkStop: TourStop

    @BeforeEach
    fun setup() {
        tourService = TourService()
        venueService = VenueService()
        tourStopService =
            TourStopService(
                tourService,
                venueService,
            )
        reportService =
            ReportService(
                tourService,
                venueService,
                tourStopService,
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
        venueService.addVenue(avivaStadium)
        venueService.addVenue(crokePark)

        avivaStop =
            TourStop(
                erasTour.id,
                avivaStadium.id,
                50000,
                100.0,
            )

        crokeParkStop =
            TourStop(
                erasTour.id,
                crokePark.id,
                80000,
                120.0,
            )

        tourStopService.addTourStop(avivaStop)
        tourStopService.addTourStop(crokeParkStop)
    }

    @Test
    fun `revenue is calculated correctly`() {
        assertEquals(
            5000000.0,
            reportService.calculateRevenue(avivaStop),
            0.01,
        )
    }

    @Test
    fun `revenue is zero when no tickets are sold`() {
        val stop = avivaStop.copy(ticketsSold = 0)

        assertEquals(
            0.0,
            reportService.calculateRevenue(stop),
            0.01,
        )
    }

    @Test
    fun `setup cost is retrieved from the correct venue`() {
        assertEquals(
            100000.0,
            reportService.calculateSetupCost(avivaStop),
            0.01,
        )

        assertEquals(
            150000.0,
            reportService.calculateSetupCost(crokeParkStop),
            0.01,
        )
    }

    @Test
    fun `calculating setup cost for an invalid venue throws exception`() {
        val stop = avivaStop.copy(venueId = 999)

        assertThrows(IllegalArgumentException::class.java) {
            reportService.calculateSetupCost(stop)
        }
    }

    @Test
    fun `profit is calculated correctly`() {
        assertEquals(
            4900000.0,
            reportService.calculateProfit(avivaStop),
            0.01,
        )
    }

    @Test
    fun `loss is calculated correctly`() {
        val stop = avivaStop.copy(ticketsSold = 500)

        assertEquals(
            -50000.0,
            reportService.calculateProfit(stop),
            0.01,
        )
    }

    @Test
    fun `profit is zero when revenue equals setup cost`() {
        val stop = avivaStop.copy(ticketsSold = 1000)

        assertEquals(
            0.0,
            reportService.calculateProfit(stop),
            0.01,
        )
    }

    @Test
    fun `occupancy percentage is calculated correctly`() {
        assertEquals(
            96.71,
            reportService.calculateOccupancy(avivaStop),
            0.01,
        )
    }

    @Test
    fun `occupancy is zero when no tickets are sold`() {
        val stop = avivaStop.copy(ticketsSold = 0)

        assertEquals(
            0.0,
            reportService.calculateOccupancy(stop),
            0.01,
        )
    }

    @Test
    fun `occupancy is one hundred percent when venue is sold out`() {
        val stop =
            avivaStop.copy(
                ticketsSold = avivaStadium.capacity,
            )

        assertEquals(
            100.0,
            reportService.calculateOccupancy(stop),
            0.01,
        )
    }

    @Test
    fun `calculating occupancy for an invalid venue throws exception`() {
        val stop = avivaStop.copy(venueId = 999)

        assertThrows(IllegalArgumentException::class.java) {
            reportService.calculateOccupancy(stop)
        }
    }

    @Test
    fun `calculating occupancy with zero capacity throws exception`() {
        avivaStadium.capacity = 0

        assertThrows(IllegalArgumentException::class.java) {
            reportService.calculateOccupancy(avivaStop)
        }
    }

    @Test
    fun `total tour ticket sales are calculated correctly`() {
        assertEquals(
            130000L,
            reportService.calculateTourTicketSales(erasTour.id),
        )
    }

    @Test
    fun `total tour revenue is calculated correctly`() {
        assertEquals(
            14600000.0,
            reportService.calculateTourRevenue(erasTour.id),
            0.01,
        )
    }

    @Test
    fun `total tour setup costs are calculated correctly`() {
        assertEquals(
            250000.0,
            reportService.calculateTourSetupCosts(erasTour.id),
            0.01,
        )
    }

    @Test
    fun `total tour profit is calculated correctly`() {
        assertEquals(
            14350000.0,
            reportService.calculateTourProfit(erasTour.id),
            0.01,
        )
    }

    @Test
    fun `tour with no stops returns zero totals`() {
        val emptyTour =
            Tour(
                0,
                "New Tour",
                "Coldplay",
                "Rock",
                2026,
                true,
            )

        tourService.addTour(emptyTour)

        assertEquals(
            0L,
            reportService.calculateTourTicketSales(emptyTour.id),
        )

        assertEquals(
            0.0,
            reportService.calculateTourRevenue(emptyTour.id),
            0.01,
        )

        assertEquals(
            0.0,
            reportService.calculateTourSetupCosts(emptyTour.id),
            0.01,
        )

        assertEquals(
            0.0,
            reportService.calculateTourProfit(emptyTour.id),
            0.01,
        )
    }

    @Test
    fun `tour totals exclude stops belonging to other tours`() {
        val otherTour =
            Tour(
                0,
                "Divide Tour",
                "Ed Sheeran",
                "Pop",
                2019,
                false,
            )

        tourService.addTour(otherTour)

        tourStopService.addTourStop(
            TourStop(
                otherTour.id,
                avivaStadium.id,
                45000,
                90.0,
            ),
        )

        assertEquals(
            14600000.0,
            reportService.calculateTourRevenue(erasTour.id),
            0.01,
        )
    }
}
