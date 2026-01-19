package android.example.db.entity

import android.arch.persistence.room.Entity
import android.arch.persistence.room.PrimaryKey
import android.example.domain.model.CurrencyDomainModel

@Entity
data class CurrencyEntity(
    @PrimaryKey
    val currencyName: String,
    val currencyRate: Float,
//    var isSaved: Boolean = false
) {

    companion object {
        fun fromDomainObject(model: CurrencyDomainModel): CurrencyEntity {
            return CurrencyEntity(
                currencyName = model.currencyName,
                currencyRate = model.currencyRate,
//                isSaved = model.isSaved
            )
        }
    }
}
//) : IEntity<CurrencyDomainModel> {
//
//    override fun toDomainObject() = CurrencyDomainModel(
//        currencyName = currencyName,
//        currencyRate = currencyRate,
//        isSaved = isSaved
//    )
//}
