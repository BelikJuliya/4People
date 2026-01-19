package android.example.db

import android.arch.persistence.room.Dao
import android.arch.persistence.room.Delete
import android.arch.persistence.room.Insert
import android.example.db.entity.CurrencyEntity

@Dao
interface CurrencyDao {

    @Insert
    fun saveCurrency(employee: CurrencyEntity)

    @Delete
    fun deleteCurrency(employee: CurrencyEntity?)
}