package android.example.db

interface IEntity<T> {

    fun toDomainObject(): T
}