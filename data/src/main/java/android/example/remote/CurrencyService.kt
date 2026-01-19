package android.example.remote

import android.example.remote.model.CurrencyListRemoteModel
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface CurrencyService {

    @GET("latest")
    suspend fun getLatestRates(
        @Header("apikey") apiKey: String,
        @Query("base") baseCurrency: String
    ): CurrencyListRemoteModel
}