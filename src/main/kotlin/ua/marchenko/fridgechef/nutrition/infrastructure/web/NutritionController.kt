package ua.marchenko.fridgechef.nutrition.infrastructure.web

import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import ua.marchenko.fridgechef.nutrition.application.port.`in`.GetDailyRationInPort
import ua.marchenko.fridgechef.nutrition.application.port.`in`.LogMealCommand
import ua.marchenko.fridgechef.nutrition.application.port.`in`.LogMealInPort
import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import java.time.LocalDate

@RestController
@RequestMapping("/api/nutrition")
class NutritionController(
    private val logMealInPort: LogMealInPort,
    private val getDailyRationInPort: GetDailyRationInPort,
) {
    @PostMapping("/log")
    fun logMeal(@RequestBody command: LogMealCommand): ResponseEntity<DailyLog> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping("/ration")
    fun getDailyRation(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) date: LocalDate,
    ): ResponseEntity<List<DailyLog>> =
        throw UnsupportedOperationException("Not yet implemented")
}
