package ua.marchenko.fridgechef.shopping.domain.model

import ua.marchenko.fridgechef.pantry.domain.valueobject.Unit
import java.time.LocalDateTime
import java.util.UUID

data class ShoppingItem(
    val id: UUID,
    val name: String,
    val quantity: Double,
    val unit: Unit,
    val isChecked: Boolean,
    val createdAt: LocalDateTime,
)
