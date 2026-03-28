package ua.marchenko.fridgechef.pantry.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity.IngredientBatchJpaEntity
import java.util.UUID

interface IngredientBatchRepository : JpaRepository<IngredientBatchJpaEntity, UUID>
