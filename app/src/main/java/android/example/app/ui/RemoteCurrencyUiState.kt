package android.example.app.ui

import android.example.domain.BaseModel

sealed class RemoteCurrencyUiState {
    object Empty : RemoteCurrencyUiState()
    object Loading : RemoteCurrencyUiState()
    class Success(val data: List<BaseModel>) : RemoteCurrencyUiState()
    class Error(val message: String) : RemoteCurrencyUiState()
}