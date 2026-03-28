package ua.marchenko.fridgechef.pantry.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity.NutritionInfoJpaEntity
import java.util.UUID

interface NutritionInfoRepository : JpaRepository<NutritionInfoJpaEntity, UUID>
