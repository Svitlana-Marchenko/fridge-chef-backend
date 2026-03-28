package ua.marchenko.fridgechef.recipe.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity.RecipeJpaEntity
import java.util.UUID

interface RecipeRepository : JpaRepository<RecipeJpaEntity, UUID>
