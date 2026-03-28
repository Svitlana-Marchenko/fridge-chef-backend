package ua.marchenko.fridgechef.planner.application.port.`in`

import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import java.time.LocalDate
import java.util.UUID

interface GetMealPlanInPort {
    fun getMealPlan(id: UUID): MealPlan?
    fun getMealPlansByDate(date: LocalDate): List<MealPlan>
}
