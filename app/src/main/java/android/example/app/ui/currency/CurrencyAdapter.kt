package android.example.app.ui.currency

import android.example.app.base.BaseRecyclerAdapter
import android.example.app.ui.common.EmptyListDelegate
import android.example.app.ui.common.ErrorDelegate
import android.example.app.ui.common.LoaderDelegate
import android.example.domain.model.CurrencyDomainModel

class CurrencyAdapter(
    saveCurrency: (event: CurrencyDomainModel) -> Unit = {},
) : BaseRecyclerAdapter(
    listOf(
        CurrencyDelegate(saveCurrency),
        ErrorDelegate(),
        EmptyListDelegate(),
        LoaderDelegate()
    )
)