package ua.marchenko.fridgechef.pantry.domain.model

import ua.marchenko.fridgechef.pantry.domain.valueobject.Category
import ua.marchenko.fridgechef.pantry.domain.valueobject.NutritionInfo
import ua.marchenko.fridgechef.pantry.domain.valueobject.Unit
import java.time.LocalDateTime
import java.util.UUID

data class Ingredient(
    val id: UUID,
    val name: String,
    val unit: Unit,
    val category: Category,
    val pcsToG: Double?,
    val pcsToMl: Double?,
    val createdAt: LocalDateTime,
    val nutritionInfo: NutritionInfo?,
    val batches: List<IngredientBatch>,
)
