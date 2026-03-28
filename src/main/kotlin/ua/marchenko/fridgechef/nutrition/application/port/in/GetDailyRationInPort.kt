package ua.marchenko.fridgechef.nutrition.application.port.`in`

import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import java.time.LocalDate

interface GetDailyRationInPort {
    fun getDailyRation(date: LocalDate): List<DailyLog>
}
