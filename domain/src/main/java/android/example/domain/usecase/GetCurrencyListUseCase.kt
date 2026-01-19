package android.example.domain.usecase

import android.example.domain.BaseModel
import android.example.domain.repository.ICurrencyRepository

class GetCurrencyListUseCase(
    private val currencyRepository: ICurrencyRepository
) {

    suspend fun getCurrencyList(apiKey: String, baseCurrency: String): List<BaseModel> {
        return currencyRepository.getLatestRates(apiKey, baseCurrency)
    }
}