package android.example.remote.model

import android.example.remote.IResponse
import android.example.domain.model.CurrencyDomainModel

data class CurrencyListRemoteModel(
    val success: Boolean,
    val timestamp: Long,
    val base: String,
    val date: String,
    val rates: Map<String, Float>
) : IResponse<List<CurrencyDomainModel>> {

    override fun toDomainObject(): List<CurrencyDomainModel> {
        return rates.map {
            CurrencyDomainModel(
                currencyName = it.key,
                currencyRate = it.value
            )
        }
    }
}
