package ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "ingredient")
class IngredientJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    var name: String = "",
    var unit: String = "",
    var category: String = "",
    var pcsToG: Double? = null,
    var pcsToMl: Double? = null,
    var createdAt: LocalDateTime = LocalDateTime.now(),
    @OneToOne(mappedBy = "ingredient", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var nutritionInfo: NutritionInfoJpaEntity? = null,
    @OneToMany(mappedBy = "ingredient", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var batches: MutableList<IngredientBatchJpaEntity> = mutableListOf(),
)
