package ua.marchenko.fridgechef.recipe.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity.RecipeIngredientJpaEntity
import java.util.UUID

interface RecipeIngredientRepository : JpaRepository<RecipeIngredientJpaEntity, UUID>
