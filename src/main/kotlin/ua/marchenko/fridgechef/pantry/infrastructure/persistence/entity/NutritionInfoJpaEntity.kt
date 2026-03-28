package ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity

import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "nutrition_info")
class NutritionInfoJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id")
    var ingredient: IngredientJpaEntity? = null,
    var caloriesPer100: Double = 0.0,
    var proteinPer100: Double = 0.0,
    var carbsPer100: Double = 0.0,
    var fatsPer100: Double = 0.0,
    var fiberPer100: Double = 0.0,
    var sugarPer100: Double = 0.0,
)
