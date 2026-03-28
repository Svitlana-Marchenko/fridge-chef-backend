package ua.marchenko.fridgechef.planner.application.port.out

import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import java.time.LocalDate
import java.util.UUID

interface LoadMealPlanPort {
    fun findById(id: UUID): MealPlan?
    fun findByDate(date: LocalDate): List<MealPlan>
}
