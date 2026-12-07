package service

import model.Tour
import persistence.Serializer

/**
 * Manages tour CRUD operations, validation,
 * searching, filtering and persistence.
 */
class TourService(
    private val serializer: Serializer? = null,
) {
    private var tours = ArrayList<Tour>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    fun addTour(tour: Tour): Boolean {
        if (!isValidTour(tour)) {
            return false
        }

        tour.id = getId()
        tours.add(tour)
        return true
    }

    fun getTours(): List<Tour> = tours

    fun findTourById(id: Int): Tour? = tours.find { it.id == id }

    fun updateTour(
        id: Int,
        updated: Tour,
    ): Boolean {
        if (!isValidTour(updated)) {
            return false
        }

        val index = tours.indexOfFirst { it.id == id }

        if (index != -1) {
            updated.id = id
            tours[index] = updated
            return true
        }

        return false
    }

    fun deleteTour(id: Int): Boolean = tours.removeIf { it.id == id }

    fun numberOfTours(): Int = tours.size

    fun searchByTourName(searchString: String): List<Tour> =
        tours.filter {
            it.tourName.contains(searchString, ignoreCase = true)
        }

    fun searchByArtist(searchString: String): List<Tour> =
        tours.filter {
            it.artist.contains(searchString, ignoreCase = true)
        }

    fun filterByGenre(genre: String): List<Tour> =
        tours.filter {
            it.genre.equals(genre, ignoreCase = true)
        }

    fun filterByYear(year: Int): List<Tour> = tours.filter { it.tourYear == year }

    fun filterByTouringStatus(isCurrentlyTouring: Boolean): List<Tour> =
        tours.filter {
            it.isCurrentlyTouring == isCurrentlyTouring
        }

    fun store() {
        serializer?.write(tours)
    }

    fun load() {
        val loadedTours =
            serializer?.read(Array<Tour>::class.java) ?: return

        tours = ArrayList(loadedTours.toList())

        lastId = (tours.maxOfOrNull { it.id } ?: -1) + 1
    }

    private fun isValidTour(tour: Tour): Boolean =
        tour.tourName.isNotBlank() &&
            tour.artist.isNotBlank() &&
            tour.genre.isNotBlank() &&
            tour.tourYear > 0
}
