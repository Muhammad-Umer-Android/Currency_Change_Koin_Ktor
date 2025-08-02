package com.application.currency_koin_ktor.presentation

import com.application.currency_koin_ktor.domain.Currency

/**
 * @Author: Umer Dev
 * @Created: 31/07/2025
 * @File: ExchangeState.kt
 */
data class ExchangeState(
    val from: Currency = Currency("United States Dollar", "USD"),
    val to: Currency = Currency("Pakistani Rupee", "PKR"),
    val amount: String = "1",
    val result: String = "",
    val allCurrencies: List<Currency> = emptyList()
)