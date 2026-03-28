package ua.marchenko.fridgechef.nutrition.application.port.out

import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import java.time.LocalDate

interface LoadDailyLogPort {
    fun findByDate(date: LocalDate): List<DailyLog>
}
