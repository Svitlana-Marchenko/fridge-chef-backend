package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.adapter

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.nutrition.application.port.out.LoadDailyLogPort
import ua.marchenko.fridgechef.nutrition.application.port.out.SaveDailyLogPort
import ua.marchenko.fridgechef.nutrition.domain.model.DailyLog
import ua.marchenko.fridgechef.nutrition.infrastructure.persistence.mapper.DailyLogMapper
import ua.marchenko.fridgechef.nutrition.infrastructure.persistence.repository.DailyLogRepository
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.repository.RecipeRepository
import java.time.LocalDate

@Component
class DailyLogPersistenceAdapter(
    private val dailyLogRepository: DailyLogRepository,
    private val recipeRepository: RecipeRepository,
    private val dailyLogMapper: DailyLogMapper,
) : LoadDailyLogPort, SaveDailyLogPort {

    override fun findByDate(date: LocalDate): List<DailyLog> =
        throw UnsupportedOperationException("Not yet implemented")

    override fun save(dailyLog: DailyLog): DailyLog =
        throw UnsupportedOperationException("Not yet implemented")
}
