package ua.marchenko.fridgechef.pantry.application.port.`in`

import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import ua.marchenko.fridgechef.pantry.domain.valueobject.Category
import ua.marchenko.fridgechef.pantry.domain.valueobject.NutritionInfo
import ua.marchenko.fridgechef.pantry.domain.valueobject.Unit as MeasurementUnit
import java.util.UUID

data class UpdateIngredientCommand(
    val id: UUID,
    val name: String,
    val unit: MeasurementUnit,
    val category: Category,
    val pcsToG: Double?,
    val pcsToMl: Double?,
    val nutritionInfo: NutritionInfo?,
)

interface UpdateIngredientInPort {
    fun updateIngredient(command: UpdateIngredientCommand): Ingredient
}
