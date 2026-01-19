package android.example.app.di

import android.example.domain.repository.ICurrencyRepository
import android.example.domain.usecase.DeleteCurrencyUseCase
import android.example.domain.usecase.GetCurrencyListUseCase
import android.example.domain.usecase.SaveCurrencyUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
class DomainModule {

    @Provides
    fun provideCurrencyListUseCase(repository: ICurrencyRepository): GetCurrencyListUseCase {
        return GetCurrencyListUseCase(repository)
    }

    @Provides
    fun provideSaveCurrencyUseCase(repository: ICurrencyRepository): SaveCurrencyUseCase {
        return SaveCurrencyUseCase(repository)
    }

    @Provides
    fun provideDeleteCurrencyUseCase(repository: ICurrencyRepository): DeleteCurrencyUseCase {
        return DeleteCurrencyUseCase(repository)
    }
}