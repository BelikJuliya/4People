package android.example.domain.model

import android.example.domain.BaseModel
import android.example.domain.BaseModelPayload

data class CurrencyDomainModel(
    val currencyName: String,
    val currencyRate: Float,
    var isSaved: Boolean = false
) : BaseModel {

    override fun isIdDiff(other: BaseModel): Boolean {
        return if (other !is CurrencyDomainModel) false
        else this.currencyName == other.currencyName
    }

    override fun isContentDiff(other: BaseModel): Boolean {
        if (other !is CurrencyDomainModel) return false
        if (other.currencyRate != this.currencyRate) return false
        if (other.currencyName != this.currencyName) return false
        if (other.isSaved != this.isSaved) return false

        return true
    }

    override fun getPayloadDiff(other: BaseModel): MutableList<Any> {
        val payloads = mutableListOf<Any>()
        if (other !is CurrencyDomainModel)
            return payloads
        if (other.currencyName != this.currencyName)
            payloads.add(BaseModelPayload.CURRENCY_NAME)
        if (other.currencyRate != this.currencyRate)
            payloads.add(BaseModelPayload.CURRENCY_RATE)
        if (other.isSaved != this.isSaved)
            payloads.add(BaseModelPayload.SAVED_STATE)
        return payloads
    }
}
