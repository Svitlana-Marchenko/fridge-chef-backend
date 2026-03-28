package ua.marchenko.fridgechef.planner.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.planner.application.port.`in`.CreateMealPlanCommand
import ua.marchenko.fridgechef.planner.application.port.`in`.CreateMealPlanInPort
import ua.marchenko.fridgechef.planner.application.port.out.LoadMealPlanPort
import ua.marchenko.fridgechef.planner.application.port.out.SaveMealPlanPort
import ua.marchenko.fridgechef.planner.domain.model.MealPlan

@Service
class CreateMealPlanUseCase(
    private val loadMealPlanPort: LoadMealPlanPort,
    private val saveMealPlanPort: SaveMealPlanPort,
) : CreateMealPlanInPort {
    override fun createMealPlan(command: CreateMealPlanCommand): MealPlan =
        throw UnsupportedOperationException("Not yet implemented")
}
