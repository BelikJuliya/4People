package android.example.remote

import android.example.db.CurrencyDao
import android.example.domain.model.CurrencyDomainModel
import android.example.domain.repository.ICurrencyRepository
import android.example.db.entity.CurrencyEntity

class CurrencyRepositoryImpl(
    private val currencyService: CurrencyService,
    private val currencyDao: CurrencyDao
) : ICurrencyRepository {

    override suspend fun getLatestRates(apiKey: String, baseCurrency: String): List<CurrencyDomainModel> {
        return currencyService.getLatestRates(apiKey, baseCurrency).toDomainObject()
    }

    override suspend fun saveCurrency(currencyDomainModel: CurrencyDomainModel) {
        currencyDao.saveCurrency(CurrencyEntity.fromDomainObject(currencyDomainModel))
    }

    override suspend fun deleteCurrency(currencyDomainModel: CurrencyDomainModel) {
        currencyDao.deleteCurrency(CurrencyEntity.fromDomainObject(currencyDomainModel))
    }
}