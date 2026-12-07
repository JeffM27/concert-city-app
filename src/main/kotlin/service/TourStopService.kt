package service

import model.TourStop
import persistence.Serializer

/**
 * Manages relationships between tours and venues,
 * ensuring valid assignments, ticket sales and pricing.
 */
class TourStopService(
    private val tourService: TourService,
    private val venueService: VenueService,
    private val serializer: Serializer? = null,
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

    fun findTourStop(
        tourId: Int,
        venueId: Int,
    ): TourStop? =
        tourStops.find {
            it.tourId == tourId && it.venueId == venueId
        }

    fun getStopsForTour(tourId: Int): List<TourStop> = tourStops.filter { it.tourId == tourId }

    fun getStopsForVenue(venueId: Int): List<TourStop> = tourStops.filter { it.venueId == venueId }

    fun numberOfTourStops(): Int = tourStops.size

    fun updateTourStop(
        tourId: Int,
        venueId: Int,
        ticketsSold: Int,
        ticketPrice: Double,
    ): Boolean {
        val tourStop =
            findTourStop(tourId, venueId)
                ?: return false

        val venue =
            venueService.findVenueById(venueId)
                ?: return false

        if (tourService.findTourById(tourId) == null) {
            return false
        }

        if (ticketsSold < 0 ||
            ticketsSold > venue.capacity ||
            ticketPrice < 0 ||
            !ticketPrice.isFinite()
        ) {
            return false
        }

        tourStop.ticketsSold = ticketsSold
        tourStop.ticketPrice = ticketPrice

        return true
    }

    fun deleteTourStop(
        tourId: Int,
        venueId: Int,
    ): Boolean =
        tourStops.removeIf {
            it.tourId == tourId && it.venueId == venueId
        }

    fun deleteStopsForTour(tourId: Int): Boolean = tourStops.removeIf { it.tourId == tourId }

    fun deleteStopsForVenue(venueId: Int): Boolean = tourStops.removeIf { it.venueId == venueId }

    fun canUpdateVenueCapacity(
        venueId: Int,
        newCapacity: Int,
    ): Boolean =
        !(
            newCapacity <= 0 ||
                venueService.findVenueById(venueId) == null
        ) &&
            getStopsForVenue(venueId).all {
                it.ticketsSold <= newCapacity
            }

    fun store() {
        serializer?.write(tourStops)
    }

    fun load() {
        val loadedStops =
            serializer?.read(Array<TourStop>::class.java) ?: return

        tourStops.clear()

        loadedStops.forEach {
            addTourStop(it)
        }
    }
}
