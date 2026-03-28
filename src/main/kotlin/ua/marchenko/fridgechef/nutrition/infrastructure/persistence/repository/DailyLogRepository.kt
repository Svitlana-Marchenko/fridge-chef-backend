package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.nutrition.infrastructure.persistence.entity.DailyLogJpaEntity
import java.time.LocalDate
import java.util.UUID

interface DailyLogRepository : JpaRepository<DailyLogJpaEntity, UUID> {
    fun findByDate(date: LocalDate): List<DailyLogJpaEntity>
}
