package service

import model.Tour

class TourService {

    private var tours = ArrayList<Tour>()
    private var lastId = 0

    private fun getId(): Int = lastId++

    fun addTour(tour: Tour) {
        tour.id = getId()
        tours.add(tour)
    }

    fun getTours(): List<Tour> = tours

    fun findTourById(id: Int): Tour? = tours.find { it.id == id }

    fun updateTour(
        id: Int,
        updated: Tour,
    ): Boolean {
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
}