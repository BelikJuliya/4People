package android.example.app.ui.currency

import android.example.app.ui.RemoteCurrencyUiState
import android.example.app.R
import android.example.app.base.viewBinding
import android.example.app.databinding.FragmentBaseRecyclerBinding
import android.example.app.ui.DbCurrencyUiState
import android.example.domain.model.Empty
import android.example.domain.model.Error
import android.example.domain.model.Loader
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CurrencyFragment : Fragment(R.layout.fragment_base_recycler) {

    private val viewModel: CurrencyViewModel by viewModels()

    private val binding: FragmentBaseRecyclerBinding by viewBinding()

    private val currencyAdapter by lazy {
        CurrencyAdapter(
            saveCurrency = {
                viewModel.saveCurrency(it)
            }
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding) {
            viewModel.fetchCurrencyList(
                resources.getString(R.string.api_key),
                resources.getString(R.string.base_currency)
            )
            viewLifecycleOwner.lifecycleScope.launch {
                viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.remoteCurrencyUiState.collect {
                        when (it) {
                            is RemoteCurrencyUiState.Empty -> currencyAdapter.submitItem(Empty())
                            is RemoteCurrencyUiState.Loading -> currencyAdapter.submitItem(Loader())
                            is RemoteCurrencyUiState.Error -> currencyAdapter.submitItem(Error(it.message))
                            is RemoteCurrencyUiState.Success -> currencyAdapter.submitList(it.data.toMutableList())
                        }
                    }
                }
            }

            viewLifecycleOwner.lifecycleScope.launch {
                viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    viewModel.dBCurrencyUiState.collect {
                        when (it) {
                            is DbCurrencyUiState.Empty -> {

                            }
                            is DbCurrencyUiState.Loading -> {

                            }
                            is DbCurrencyUiState.Error -> {

                            }
                            is DbCurrencyUiState.Success -> {

                            }
                        }
                    }
                }
            }

            rvRecycler.apply {
                adapter = currencyAdapter
                layoutManager = LinearLayoutManager(context)
            }

            refreshLayout.setOnRefreshListener {
                viewModel.fetchCurrencyList(
                    resources.getString(R.string.api_key),
                    resources.getString(R.string.base_currency)
                )
            }
        }
    }
}