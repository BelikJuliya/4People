package android.example.app.ui.currency

import android.example.app.ui.DbCurrencyUiState
import android.example.app.ui.RemoteCurrencyUiState
import android.example.domain.model.CurrencyDomainModel
import android.example.domain.usecase.DeleteCurrencyUseCase
import android.example.domain.usecase.GetCurrencyListUseCase
import android.example.domain.usecase.SaveCurrencyUseCase
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CurrencyViewModel @Inject constructor(
    private val getCurrencyUseCase: GetCurrencyListUseCase,
    private val saveCurrencyUseCase: SaveCurrencyUseCase,
    private val deleteCurrencyUseCase: DeleteCurrencyUseCase
) : ViewModel() {

    private val _remoteCurrencyUiState = MutableStateFlow<RemoteCurrencyUiState>(RemoteCurrencyUiState.Empty)
    val remoteCurrencyUiState: StateFlow<RemoteCurrencyUiState> = _remoteCurrencyUiState

    private val _dBCurrencyUiState = MutableStateFlow<DbCurrencyUiState>(DbCurrencyUiState.Empty)
    val dBCurrencyUiState: StateFlow<DbCurrencyUiState> = _dBCurrencyUiState

    fun fetchCurrencyList(apiKey: String, baseCurrency: String) {
        _remoteCurrencyUiState.value = RemoteCurrencyUiState.Loading
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val currencyList = getCurrencyUseCase.getCurrencyList(apiKey, baseCurrency)
                Log.d("Debug", "getCurrencyList: $currencyList")
                _remoteCurrencyUiState.value = RemoteCurrencyUiState.Success(data = currencyList)
            } catch (ex: Exception) {
                _remoteCurrencyUiState.value = RemoteCurrencyUiState.Error(ex.message ?: "")
            }
        }
    }

    fun saveCurrency(currency: CurrencyDomainModel) {
        _dBCurrencyUiState.value = DbCurrencyUiState.Loading
        viewModelScope.launch(Dispatchers.IO) {
            try {
                saveCurrencyUseCase.saveCurrency(currency)
                _dBCurrencyUiState.value = DbCurrencyUiState.Success
            } catch (ex: Exception) {
                _dBCurrencyUiState.value = DbCurrencyUiState.Error(ex.message ?: "")
            }
        }
    }

    fun deleteCurrency(currency: CurrencyDomainModel){
        _dBCurrencyUiState.value = DbCurrencyUiState.Loading
        viewModelScope.launch(Dispatchers.IO) {
            try {
                deleteCurrencyUseCase.deleteCurrency(currency)
                _dBCurrencyUiState.value = DbCurrencyUiState.Success
            } catch (ex: Exception) {
                _dBCurrencyUiState.value = DbCurrencyUiState.Error(ex.message ?: "")
            }
        }
    }
}