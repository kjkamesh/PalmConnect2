package com.simats.palmconnect.app.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.simats.palmconnect.app.data.repository.CreditRepository
import com.simats.palmconnect.app.data.repository.InsuranceRepository
import com.simats.palmconnect.app.ui.viewmodel.CreditViewModel
import com.simats.palmconnect.app.ui.viewmodel.InsuranceViewModel

class ViewModelFactory(private val insuranceRepository: InsuranceRepository, private val creditRepository: CreditRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InsuranceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return InsuranceViewModel(insuranceRepository) as T
        }
        if (modelClass.isAssignableFrom(CreditViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CreditViewModel(creditRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
