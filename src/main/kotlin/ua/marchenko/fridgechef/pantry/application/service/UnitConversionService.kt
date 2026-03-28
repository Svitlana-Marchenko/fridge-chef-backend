package ua.marchenko.fridgechef.pantry.application.service

import ua.marchenko.fridgechef.pantry.domain.valueobject.Unit as MeasurementUnit

/**
 * Converts a quantity from one measurement unit to another.
 *
 * Conversion rules:
 * - Same unit: return quantity as-is
 * - PCS ↔ G: use pcsToG factor (null means conversion not supported)
 * - PCS ↔ ML: use pcsToMl factor (null means conversion not supported)
 * - G ↔ ML: always incompatible, never convert
 */
interface UnitConversionService {
    fun convert(
        quantity: Double,
        from: MeasurementUnit,
        to: MeasurementUnit,
        pcsToG: Double?,
        pcsToMl: Double?,
    ): Double
}
