package ua.marchenko.fridgechef.nutrition.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.nutrition.application.port.`in`.GetDailyRationInPort
import ua.marchenko.fridgechef.nutrition.application.port.out.LoadDailyLogPort
import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import java.time.LocalDate

@Service
class GetDailyRationUseCase(
    private val loadDailyLogPort: LoadDailyLogPort,
) : GetDailyRationInPort {
    override fun getDailyRation(date: LocalDate): List<DailyLog> =
        throw UnsupportedOperationException("Not yet implemented")
}
