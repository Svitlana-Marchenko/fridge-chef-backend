package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.entity

import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity.RecipeJpaEntity
import java.time.LocalDate
import java.util.UUID

@Entity
@Table(name = "daily_log")
class DailyLogJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    var date: LocalDate = LocalDate.now(),
    var mealType: String = "",
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recipe_id")
    var recipe: RecipeJpaEntity? = null,
)
