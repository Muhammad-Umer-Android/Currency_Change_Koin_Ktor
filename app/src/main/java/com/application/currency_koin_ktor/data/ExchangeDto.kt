package com.application.currency_koin_ktor.data

import kotlinx.serialization.Serializable

/**
 * @Author: Umer Dev
 * @Created: 31/07/2025
 * @File: ExchangeDto.kt
 */
@Serializable
data class ExchangeDto(
    val conversion_result: Double
)