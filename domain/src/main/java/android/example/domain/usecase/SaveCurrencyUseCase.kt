package android.example.domain.usecase

import android.example.domain.model.CurrencyDomainModel
import android.example.domain.repository.ICurrencyRepository

class SaveCurrencyUseCase(
    private val currencyRepository: ICurrencyRepository
) {

    suspend fun saveCurrency(currency: CurrencyDomainModel) {
        return currencyRepository.saveCurrency(currency)
    }
}