package com.application.currency_koin_ktor.presentation

/**
 * @Author: Umer Dev
 * @Created: 31/07/2025
 * @File: ExchangeAction.kt
 */
sealed interface ExchangeAction {

    data class Input(val value: String) : ExchangeAction
    data object Clear : ExchangeAction
    data object Delete : ExchangeAction
    data class SelectedFrom(val index: Int) : ExchangeAction
    data class SelectedTo(val index: Int) : ExchangeAction

}