package ua.marchenko.fridgechef.recipe.infrastructure.persistence.entity

import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Convert
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import ua.marchenko.fridgechef.recipe.infrastructure.persistence.converter.JsonListConverter
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(name = "recipe")
class RecipeJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    var name: String = "",
    var description: String? = null,
    @Convert(converter = JsonListConverter::class)
    @Column(columnDefinition = "jsonb")
    var steps: MutableList<String> = mutableListOf(),
    @Column(name = "is_favorite")
    var isFavorite: Boolean = false,
    var createdAt: LocalDateTime = LocalDateTime.now(),
    @OneToMany(mappedBy = "recipe", cascade = [CascadeType.ALL], fetch = FetchType.LAZY)
    var ingredients: MutableList<RecipeIngredientJpaEntity> = mutableListOf(),
)
