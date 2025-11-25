package ru.urfu.chucknorrisdemo.di

import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ru.urfu.chucknorrisdemo.domain.repository.FactsRepository
import ru.urfu.chucknorrisdemo.presentation.viewModel.PagerViewModel
import ru.urfu.chucknorrisdemo.presentation.viewModel.RefreshViewModel

val rootModule = module {
    singleOf(::FactsRepository)
    singleOf(::PagerViewModel)
    singleOf(::RefreshViewModel)
}