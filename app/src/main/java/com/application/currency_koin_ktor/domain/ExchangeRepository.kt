package com.application.currency_koin_ktor.domain

/**
 * @Author: Umer Dev
 * @Created: 31/07/2025
 * @File: ExchangeRepository.kt
 */
interface ExchangeRepository {

    suspend fun convert(
        fromCurrency: String,
        toCurrency: String,
        amount: Double
    ): Double

    suspend fun getAllCurrencies(): List<Currency>

}