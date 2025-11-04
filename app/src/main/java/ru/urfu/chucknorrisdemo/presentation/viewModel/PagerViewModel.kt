package ru.urfu.chucknorrisdemo.presentation.viewModel;

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.urfu.chucknorrisdemo.domain.model.FactEntity
import ru.urfu.chucknorrisdemo.domain.repository.FactsRepository

class PagerViewModel(
    private val repository: FactsRepository
): ViewModel() {
    private val mutableState = MutableStateFlow<List<FactEntity>>(emptyList())
    val factsState = mutableState.asStateFlow()

    private val currentPageOfMutableState = MutableStateFlow(0)
    val currentPage = currentPageOfMutableState.asStateFlow()

    init {
        loadFacts()
    }

    fun loadFacts() {
        viewModelScope.launch {
            mutableState.value = repository.getFacts()
        }
    }
}
