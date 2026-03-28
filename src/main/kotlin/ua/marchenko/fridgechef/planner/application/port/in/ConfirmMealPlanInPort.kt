package ua.marchenko.fridgechef.planner.application.port.`in`

import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import java.util.UUID

interface ConfirmMealPlanInPort {
    fun confirmMealPlan(id: UUID): MealPlan
}
