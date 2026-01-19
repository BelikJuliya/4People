package android.example.db

import android.arch.persistence.room.Database
import android.arch.persistence.room.RoomDatabase
import android.example.db.entity.CurrencyEntity

@Database(entities = [CurrencyEntity::class], version = 1)
abstract class CurrencyDataBase: RoomDatabase() {
    abstract fun channelDao(): CurrencyDao
}