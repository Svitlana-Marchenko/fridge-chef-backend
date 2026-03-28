package ua.marchenko.fridgechef.nutrition.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.nutrition.application.port.`in`.LogMealCommand
import ua.marchenko.fridgechef.nutrition.application.port.`in`.LogMealInPort
import ua.marchenko.fridgechef.nutrition.application.port.out.LoadDailyLogPort
import ua.marchenko.fridgechef.nutrition.application.port.out.SaveDailyLogPort
import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog

@Service
class LogMealUseCase(
    private val loadDailyLogPort: LoadDailyLogPort,
    private val saveDailyLogPort: SaveDailyLogPort,
) : LogMealInPort {
    override fun logMeal(command: LogMealCommand): DailyLog =
        throw UnsupportedOperationException("Not yet implemented")
}
