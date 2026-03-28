package ua.marchenko.fridgechef.shopping.infrastructure.persistence.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "shopping_item")
class ShoppingItemJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    var name: String = "",
    var quantity: Double = 0.0,
    var unit: String = "",
    @Column(name = "is_checked")
    var isChecked: Boolean = false,
    var createdAt: LocalDateTime = LocalDateTime.now(),
)
