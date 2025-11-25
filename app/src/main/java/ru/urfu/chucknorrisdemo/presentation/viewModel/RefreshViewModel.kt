package ru.urfu.chucknorrisdemo.presentation.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.urfu.chucknorrisdemo.domain.model.FactEntity
import ru.urfu.chucknorrisdemo.domain.repository.FactsRepository

class RefreshViewModel(
    private val repository: FactsRepository
): ViewModel() {

    private val mutableStateOfFact = MutableStateFlow<FactEntity?>(null)
    val currentFact = mutableStateOfFact.asStateFlow()

    private val mutableStateOfLoading = MutableStateFlow(false)
    val isLoading = mutableStateOfLoading.asStateFlow()

    init {
        loadRandomFact()
    }

    fun loadRandomFact() {
        mutableStateOfLoading.value = true
        viewModelScope.launch {
            val facts = repository.getFacts()
            mutableStateOfFact.value = facts.random()
            mutableStateOfLoading.value = false
        }
    }
}