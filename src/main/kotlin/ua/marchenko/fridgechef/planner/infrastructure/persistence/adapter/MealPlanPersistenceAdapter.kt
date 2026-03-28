package ua.marchenko.fridgechef.planner.infrastructure.persistence.adapter

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.planner.application.port.out.LoadMealPlanPort
import ua.marchenko.fridgechef.planner.application.port.out.SaveMealPlanPort
import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import ua.marchenko.fridgechef.planner.infrastructure.persistence.mapper.MealPlanMapper
import ua.marchenko.fridgechef.planner.infrastructure.persistence.repository.MealPlanRepository
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.repository.RecipeRepository
import java.time.LocalDate
import java.util.UUID

@Component
class MealPlanPersistenceAdapter(
    private val mealPlanRepository: MealPlanRepository,
    private val recipeRepository: RecipeRepository,
    private val mealPlanMapper: MealPlanMapper,
) : LoadMealPlanPort, SaveMealPlanPort {

    override fun findById(id: UUID): MealPlan? =
        throw UnsupportedOperationException("Not yet implemented")

    override fun findByDate(date: LocalDate): List<MealPlan> =
        throw UnsupportedOperationException("Not yet implemented")

    override fun save(mealPlan: MealPlan): MealPlan =
        throw UnsupportedOperationException("Not yet implemented")
}
