package ua.marchenko.fridgechef.pantry.application.service

import ua.marchenko.fridgechef.pantry.domain.model.IngredientBatch

/**
 * Deducts a quantity from ingredient batches using FIFO order.
 * Batches are consumed by expiresAt ascending (nulls last — items with no expiry
 * are consumed after all dated batches).
 */
interface BatchDeductionService {
    fun deduct(batches: List<IngredientBatch>, quantity: Double): List<IngredientBatch>
}
