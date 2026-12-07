package persistence

/**
 * Defines the contract for saving and loading application data.
 */
interface Serializer {
    fun write(obj: Any?)

    fun <T> read(classType: Class<T>): T
}
