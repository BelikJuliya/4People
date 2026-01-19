package android.example.domain.repository

import android.example.domain.model.CurrencyDomainModel

interface ICurrencyRepository {

    suspend fun getLatestRates(apiKey: String, baseCurrency: String): List<CurrencyDomainModel>

    suspend fun saveCurrency(currencyDomainModel: CurrencyDomainModel)

    suspend fun deleteCurrency(currencyDomainModel: CurrencyDomainModel)
}