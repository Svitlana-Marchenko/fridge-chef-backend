package ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity

import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import ua.marchenko.fridgechef.pantry.infrastructure.persistence.entity.IngredientJpaEntity
import java.util.UUID

@Entity
@Table(name = "recipe_ingredient")
class RecipeIngredientJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipe_id")
    var recipe: RecipeJpaEntity? = null,
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ingredient_id")
    var ingredient: IngredientJpaEntity? = null,
    var quantity: Double = 0.0,
    var unit: String = "",
)
