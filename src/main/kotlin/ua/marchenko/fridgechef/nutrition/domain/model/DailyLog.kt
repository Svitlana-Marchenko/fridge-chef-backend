package ua.marchenko.fridgechef.nutrition.domain.model

import ua.marchenko.fridgechef.planner.domain.valueobject.MealType
import java.time.LocalDate
import java.util.UUID

data class DailyLog(
    val id: UUID,
    val date: LocalDate,
    val mealType: MealType,
    val recipeId: UUID,
)
