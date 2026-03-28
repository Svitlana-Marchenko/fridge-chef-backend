package ua.marchenko.fridgechef.pantry.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity.IngredientJpaEntity
import java.util.UUID

interface IngredientRepository : JpaRepository<IngredientJpaEntity, UUID>
