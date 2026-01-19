package android.example.app.ui.currency

import android.example.app.R
import android.example.app.base.AdapterDelegate
import android.example.app.base.BaseViewHolder
import android.example.app.databinding.ItemCurrencyBinding
import android.example.domain.BaseModel
import android.example.domain.BaseModelPayload
import android.example.domain.model.CurrencyDomainModel
import android.view.ViewGroup

class CurrencyViewHolder(
    val parent: ViewGroup,
    private val saveCurrency: (currency: CurrencyDomainModel) -> Unit = {},
    private val removeFromSaved: (currency: CurrencyDomainModel) -> Unit = {}
) : BaseViewHolder(parent, R.layout.item_currency) {

    private lateinit var binding: ItemCurrencyBinding

    override fun bind(model: BaseModel, viewHolder: BaseViewHolder) {
        binding = ItemCurrencyBinding.bind(itemView)
        with(binding) {
            model as CurrencyDomainModel
            bindName(model)
            bindRate(model)
            bindSavedState(model)
            root.setOnClickListener {
                if (model.isSaved) {
                    removeFromSaved(model)
                } else {
                    saveCurrency(model)
                }
                //model.isSaved = !model.isSaved
                //bindSavedState(model)
            }
        }
    }

    private fun bindName(model: BaseModel) {
        model as CurrencyDomainModel
        with(binding) {
            tvCurrencyName.text = model.currencyName
        }
    }

    private fun bindRate(model: BaseModel) {
        model as CurrencyDomainModel
        with(binding) {
            tvCurrencyRate.text = model.currencyRate.toString()
        }
    }

    private fun bindSavedState(model: BaseModel) {
        model as CurrencyDomainModel
        with(binding) {
            if (model.isSaved) {
                ivSaveIcon.setImageResource(R.drawable.ic_saved)
            } else {
                ivSaveIcon.setImageResource(R.drawable.ic_unsaved)
            }
        }
    }

    override fun bindPayload(
        model: BaseModel,
        viewHolder: BaseViewHolder,
        payloads: MutableList<Any>
    ) {
        payloads.forEach {
            when (it) {
                BaseModelPayload.CURRENCY_NAME -> bindName(model)
                BaseModelPayload.CURRENCY_RATE -> bindRate(model)
                BaseModelPayload.SAVED_STATE -> bindSavedState(model)
            }
        }
    }
}

class CurrencyDelegate(
    private val saveCurrency: (currency: CurrencyDomainModel) -> Unit = {},
    private val removeFromSaved: (currency: CurrencyDomainModel) -> Unit = {}
) : AdapterDelegate {

    override fun onCreateViewHolder(parent: ViewGroup): BaseViewHolder =
        CurrencyViewHolder(
            parent,
            saveCurrency,
            removeFromSaved
        )

    override fun isValidType(baseModel: BaseModel): Boolean = baseModel is CurrencyDomainModel
}