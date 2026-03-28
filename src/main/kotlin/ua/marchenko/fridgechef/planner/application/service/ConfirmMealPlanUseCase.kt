package ua.marchenko.fridgechef.planner.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.planner.application.port.`in`.ConfirmMealPlanInPort
import ua.marchenko.fridgechef.planner.application.port.out.LoadMealPlanPort
import ua.marchenko.fridgechef.planner.application.port.out.SaveMealPlanPort
import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import java.util.UUID

@Service
class ConfirmMealPlanUseCase(
    private val loadMealPlanPort: LoadMealPlanPort,
    private val saveMealPlanPort: SaveMealPlanPort,
) : ConfirmMealPlanInPort {
    override fun confirmMealPlan(id: UUID): MealPlan =
        throw UnsupportedOperationException("Not yet implemented")
}
