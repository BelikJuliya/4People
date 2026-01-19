package android.example.domain.usecase

import android.example.domain.model.CurrencyDomainModel
import android.example.domain.repository.ICurrencyRepository

class DeleteCurrencyUseCase(
    private val currencyRepository: ICurrencyRepository
) {

    suspend fun deleteCurrency(currency: CurrencyDomainModel) {
        return currencyRepository.deleteCurrency(currency)
    }
}