package model

/**
 * Represents the many-to-many relationship between
 * a tour and a venue, including ticket sales and pricing.
 */
data class TourStop(
    var tourId: Int = 0,
    var venueId: Int = 0,
    var ticketsSold: Int = 0,
    var ticketPrice: Double = 0.0,
) {
    override fun toString(): String =
        "Tour ID: $tourId | Venue ID: $venueId | " +
            "Tickets Sold: $ticketsSold | Ticket Price: €$ticketPrice\n"
}
