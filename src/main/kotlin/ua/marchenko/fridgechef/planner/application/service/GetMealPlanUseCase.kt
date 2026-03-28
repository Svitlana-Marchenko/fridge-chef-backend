package ua.marchenko.fridgechef.planner.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.planner.application.port.`in`.GetMealPlanInPort
import ua.marchenko.fridgechef.planner.application.port.out.LoadMealPlanPort
import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import java.time.LocalDate
import java.util.UUID

@Service
class GetMealPlanUseCase(
    private val loadMealPlanPort: LoadMealPlanPort,
) : GetMealPlanInPort {
    override fun getMealPlan(id: UUID): MealPlan? =
        throw UnsupportedOperationException("Not yet implemented")

    override fun getMealPlansByDate(date: LocalDate): List<MealPlan> =
        throw UnsupportedOperationException("Not yet implemented")
}
