package ua.marchenko.fridgechef.planner.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.planner.infrastructure.persistence.entity.MealPlanJpaEntity
import java.time.LocalDate
import java.util.UUID

interface MealPlanRepository : JpaRepository<MealPlanJpaEntity, UUID> {
    fun findByDate(date: LocalDate): List<MealPlanJpaEntity>
}
