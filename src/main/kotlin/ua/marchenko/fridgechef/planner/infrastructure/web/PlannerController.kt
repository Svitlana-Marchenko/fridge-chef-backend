package ua.marchenko.fridgechef.planner.infrastructure.web

import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import ua.marchenko.fridgechef.planner.application.port.`in`.ConfirmMealPlanInPort
import ua.marchenko.fridgechef.planner.application.port.`in`.CreateMealPlanCommand
import ua.marchenko.fridgechef.planner.application.port.`in`.CreateMealPlanInPort
import ua.marchenko.fridgechef.planner.application.port.`in`.GetMealPlanInPort
import ua.marchenko.fridgechef.planner.domain.model.MealPlan
import java.time.LocalDate
import java.util.UUID

@RestController
@RequestMapping("/api/planner")
class PlannerController(
    private val createMealPlanInPort: CreateMealPlanInPort,
    private val confirmMealPlanInPort: ConfirmMealPlanInPort,
    private val getMealPlanInPort: GetMealPlanInPort,
) {
    @PostMapping
    fun createMealPlan(@RequestBody command: CreateMealPlanCommand): ResponseEntity<MealPlan> =
        throw UnsupportedOperationException("Not yet implemented")

    @PostMapping("/{id}/confirm")
    fun confirmMealPlan(@PathVariable id: UUID): ResponseEntity<MealPlan> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping("/{id}")
    fun getMealPlan(@PathVariable id: UUID): ResponseEntity<MealPlan> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping
    fun getMealPlansByDate(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) date: LocalDate,
    ): ResponseEntity<List<MealPlan>> =
        throw UnsupportedOperationException("Not yet implemented")
}
