package ua.marchenko.fridgechef.pantry.application.port.`in`

import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import ua.marchenko.fridgechef.pantry.domain.valueobject.Category
import ua.marchenko.fridgechef.pantry.domain.valueobject.NutritionInfo
import ua.marchenko.fridgechef.pantry.domain.valueobject.Unit as MeasurementUnit

data class AddIngredientCommand(
    val name: String,
    val unit: MeasurementUnit,
    val category: Category,
    val pcsToG: Double?,
    val pcsToMl: Double?,
    val nutritionInfo: NutritionInfo?,
)

interface AddIngredientInPort {
    fun addIngredient(command: AddIngredientCommand): Ingredient
}
