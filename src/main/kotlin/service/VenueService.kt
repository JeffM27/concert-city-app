package service

import model.Venue

class VenueService {

    private var venues = ArrayList<Venue>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    fun addVenue(venue: Venue) {
        venue.id = getId()
        venues.add(venue)
    }

    fun getVenues(): List<Venue> = venues

    fun findVenueById(id: Int): Venue? =
        venues.find { it.id == id }

    fun updateVenue(
        id: Int,
        updated: Venue,
    ): Boolean {
        val index = venues.indexOfFirst { it.id == id }

        if (index != -1) {
            updated.id = id
            venues[index] = updated
            return true
        }

        return false
    }

    fun deleteVenue(id: Int): Boolean =
        venues.removeIf { it.id == id }

    fun numberOfVenues(): Int = venues.size
}