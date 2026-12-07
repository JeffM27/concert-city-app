package service

import model.TourStop

/**
 * Generates financial and attendance calculations
 * for individual tour stops and overall tours.
 *
 * Estimated profit is calculated using ticket revenue
 * minus venue setup costs.
 */
class ReportService(
    private val tourService: TourService,
    private val venueService: VenueService,
    private val tourStopService: TourStopService,
) {
    fun calculateRevenue(tourStop: TourStop): Double = tourStop.ticketsSold * tourStop.ticketPrice

    fun calculateSetupCost(tourStop: TourStop): Double {
        val venue =
            venueService.findVenueById(tourStop.venueId)
                ?: throw IllegalArgumentException("Venue not found")

        return venue.costPerSetup
    }

    fun calculateProfit(tourStop: TourStop): Double = calculateRevenue(tourStop) - calculateSetupCost(tourStop)

    fun calculateOccupancy(tourStop: TourStop): Double {
        val venue =
            venueService.findVenueById(tourStop.venueId)
                ?: throw IllegalArgumentException("Venue not found")

        require(venue.capacity > 0) {
            "Venue capacity must be greater than zero"
        }

        return tourStop.ticketsSold.toDouble() /
            venue.capacity * 100
    }

    fun calculateTourTicketSales(tourId: Int): Long =
        tourStopService
            .getStopsForTour(tourId)
            .sumOf { it.ticketsSold.toLong() }

    fun calculateTourRevenue(tourId: Int): Double =
        tourStopService
            .getStopsForTour(tourId)
            .sumOf { calculateRevenue(it) }

    fun calculateTourSetupCosts(tourId: Int): Double =
        tourStopService
            .getStopsForTour(tourId)
            .sumOf { calculateSetupCost(it) }

    fun calculateTourProfit(tourId: Int): Double =
        calculateTourRevenue(tourId) -
            calculateTourSetupCosts(tourId)
}
