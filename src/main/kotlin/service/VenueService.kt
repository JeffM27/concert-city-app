package service

import model.Venue
import persistence.Serializer

class VenueService(
    private val serializer: Serializer? = null,
) {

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

    fun searchByVenueName(searchString: String): List<Venue> =
        venues.filter {
            it.name.contains(searchString, ignoreCase = true)
        }

    fun filterByCity(city: String): List<Venue> =
        venues.filter {
            it.city.equals(city, ignoreCase = true)
        }

    fun filterByCountry(country: String): List<Venue> =
        venues.filter {
            it.country.equals(country, ignoreCase = true)
        }

    fun store() {
        serializer?.write(venues)
    }

    fun load() {
        val loadedVenues =
            serializer?.read(Array<Venue>::class.java) ?: return

        venues = ArrayList(loadedVenues.toList())

        lastId = (venues.maxOfOrNull { it.id } ?: -1) + 1
    }
}