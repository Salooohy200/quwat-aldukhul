package com.example.quwatuldukhul

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

enum class TradeSide {
    SELL,
    BUY
}

sealed interface CalculationState {
    data object Idle : CalculationState
    data object HighLessOrEqualLow : CalculationState
    data object InvalidNumber : CalculationState
    data class Success(
        val side: TradeSide,
        val formattedPrice: String,
        val rawValue: BigDecimal
    ) : CalculationState
}

object EntryCalculator {
    private val DIVISOR = BigDecimal("3.16")
    private val DIVISION_CONTEXT = MathContext(34, RoundingMode.HALF_UP)

    fun parseDecimal(input: String): BigDecimal? {
        val cleaned = input
            .trim()
            .replace('،', '.')
            .replace(',', '.')
            .replace('٫', '.')
            .replace('٬', '.')
            .replace('٠', '0')
            .replace('١', '1')
            .replace('٢', '2')
            .replace('٣', '3')
            .replace('٤', '4')
            .replace('٥', '5')
            .replace('٦', '6')
            .replace('٧', '7')
            .replace('٨', '8')
            .replace('٩', '9')

        if (cleaned.isEmpty() || cleaned == "." || cleaned == "-" || cleaned == "+") {
            return null
        }
        return try {
            val value = BigDecimal(cleaned)
            if (value.compareTo(BigDecimal.ZERO) == 0 && cleaned.startsWith("-")) {
                BigDecimal.ZERO
            } else {
                value
            }
        } catch (_: NumberFormatException) {
            null
        }
    }

    fun calculate(
        side: TradeSide,
        highInput: String,
        lowInput: String
    ): CalculationState {
        val highText = highInput.trim()
        val lowText = lowInput.trim()

        if (highText.isEmpty() || lowText.isEmpty()) {
            return CalculationState.Idle
        }

        val high = parseDecimal(highText) ?: return CalculationState.InvalidNumber
        val low = parseDecimal(lowText) ?: return CalculationState.InvalidNumber

        if (high <= low) {
            return CalculationState.HighLessOrEqualLow
        }

        // الفرق = القمة - القاع
        val diff = high.subtract(low)

        // الناتج = الفرق ÷ 3.16 (بدون تقريب قبل إتمام المعادلة)
        val quotient = diff.divide(DIVISOR, DIVISION_CONTEXT)

        // البيع: القمة - الناتج | الشراء: القاع + الناتج
        val exactResult = when (side) {
            TradeSide.SELL -> high.subtract(quotient)
            TradeSide.BUY -> low.add(quotient)
        }

        // التقريب النهائي إلى منزلتين عشريتين باستخدام HALF_UP
        val roundedResult = exactResult.setScale(2, RoundingMode.HALF_UP)
        val formatted = roundedResult.toPlainString()

        return CalculationState.Success(
            side = side,
            formattedPrice = formatted,
            rawValue = roundedResult
        )
    }
}
