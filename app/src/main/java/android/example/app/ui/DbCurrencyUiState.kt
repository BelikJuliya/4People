package android.example.app.ui

sealed class DbCurrencyUiState {
    object Empty : DbCurrencyUiState()
    object Loading : DbCurrencyUiState()
    object Success : DbCurrencyUiState()
    class Error(val message: String) : DbCurrencyUiState()
}