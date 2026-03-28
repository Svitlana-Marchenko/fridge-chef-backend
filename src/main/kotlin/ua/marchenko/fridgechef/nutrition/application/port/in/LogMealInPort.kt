package ua.marchenko.fridgechef.nutrition.application.port.`in`

import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import ua.marchenko.fridgechef.planner.domain.valueobject.MealType
import java.time.LocalDate
import java.util.UUID

data class LogMealCommand(
    val date: LocalDate,
    val mealType: MealType,
    val recipeId: UUID,
)

interface LogMealInPort {
    fun logMeal(command: LogMealCommand): DailyLog
}
