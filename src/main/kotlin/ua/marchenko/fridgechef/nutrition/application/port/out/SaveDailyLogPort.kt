package ua.marchenko.fridgechef.nutrition.application.port.out

import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog

interface SaveDailyLogPort {
    fun save(dailyLog: DailyLog): DailyLog
}
