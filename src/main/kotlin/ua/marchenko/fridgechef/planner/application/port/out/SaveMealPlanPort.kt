package ua.marchenko.fridgechef.planner.application.port.out

import ua.marchenko.fridgechef.planner.domain.model.MealPlan

interface SaveMealPlanPort {
    fun save(mealPlan: MealPlan): MealPlan
}
