package ua.marchenko.fridgechef.pantry.domain.model

import java.time.LocalDate
import java.time.LocalDateTime
import java.util.UUID

data class IngredientBatch(
    val id: UUID,
    val ingredientId: UUID,
    val quantity: Double,
    val expiresAt: LocalDate?,
    val createdAt: LocalDateTime,
)
