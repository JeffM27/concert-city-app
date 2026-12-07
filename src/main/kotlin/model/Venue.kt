package model

/**
 * Represents a concert venue, including its location,
 * population, capacity and setup cost.
 */
data class Venue(
    var id: Int = 0,
    var name: String = "",
    var country: String = "",
    var city: String = "",
    var population: Int = 0,
    var capacity: Int = 0,
    var costPerSetup: Double = 0.0,
) {
    override fun toString(): String =
        "$id: $name | City: $city | Country: $country | " +
            "Population: $population | Capacity: $capacity | " +
            "Setup Cost: €$costPerSetup\n"
}
