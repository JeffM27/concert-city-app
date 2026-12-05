package service

import model.TourStop

class TourStopService(
    private val tourService: TourService,
    private val venueService: VenueService,
) {
    private val tourStops = ArrayList<TourStop>()

    fun addTourStop(tourStop: TourStop): Boolean {
        val tour = tourService.findTourById(tourStop.tourId)
        val venue = venueService.findVenueById(tourStop.venueId)

        if (tour == null || venue == null) {
            return false
        }

        if (findTourStop(tourStop.tourId, tourStop.venueId) != null) {
            return false
        }

        if (tourStop.ticketsSold < 0 ||
            tourStop.ticketsSold > venue.capacity ||
            tourStop.ticketPrice < 0 ||
            !tourStop.ticketPrice.isFinite()
        ) {
            return false
        }

        tourStops.add(tourStop)
        return true
    }

    fun getTourStops(): List<TourStop> = tourStops

    fun findTourStop(tourId: Int, venueId: Int): TourStop? =
        tourStops.find {
            it.tourId == tourId && it.venueId == venueId
        }

    fun getStopsForTour(tourId: Int): List<TourStop> =
        tourStops.filter { it.tourId == tourId }

    fun getStopsForVenue(venueId: Int): List<TourStop> =
        tourStops.filter { it.venueId == venueId }

    fun numberOfTourStops(): Int = tourStops.size
}