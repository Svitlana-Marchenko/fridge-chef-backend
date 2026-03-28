package ua.marchenko.fridgechef.planner.application.port.`in`

import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import ua.marchenko.fridgechef.planner.domain.valueobject.MealType
import java.time.LocalDate
import java.util.UUID

data class CreateMealPlanCommand(
    val date: LocalDate,
    val mealType: MealType,
    val recipeId: UUID,
)

interface CreateMealPlanInPort {
    fun createMealPlan(command: CreateMealPlanCommand): MealPlan
}
