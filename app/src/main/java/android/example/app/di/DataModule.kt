package android.example.app.di

import android.arch.persistence.room.Room
import android.content.Context
import android.example.db.CurrencyDao
import android.example.db.CurrencyDataBase
import android.example.domain.repository.ICurrencyRepository
import android.example.remote.CurrencyRepositoryImpl
import android.example.remote.CurrencyService
import com.chuckerteam.chucker.api.ChuckerInterceptor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DataModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(@ApplicationContext appContext: Context): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(ChuckerInterceptor(appContext))
        .build()

    @Provides
    @Singleton
    fun provideRetrofit(BASE_URL: String, client: OkHttpClient): Retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .client(client)
        .baseUrl(BASE_URL)
        .build()

    @Provides
    @Singleton
    fun provideApiService(retrofit: Retrofit): CurrencyService = retrofit.create(CurrencyService::class.java)

    @Provides
    @Singleton
    fun provideCurrencyRepository(currencyService: CurrencyService, currencyDao: CurrencyDao): ICurrencyRepository {
        return CurrencyRepositoryImpl(currencyService, currencyDao)
    }

    @Provides
    @Singleton
    fun providesBaseUrl(): String = "https://api.apilayer.com/exchangerates_data/"

    @Provides
    @Singleton
    fun provideCurrencyDao(appDatabase: CurrencyDataBase): CurrencyDao {
        return appDatabase.channelDao()
    }

    @Provides
    @Singleton
    fun provideCurrencyDatabase(@ApplicationContext appContext: Context): CurrencyDataBase {
        return Room.databaseBuilder(
            appContext,
            CurrencyDataBase::class.java,
            "RssReader"
        ).build()
    }
}