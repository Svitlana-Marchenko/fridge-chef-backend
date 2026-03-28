package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "user_profile")
class UserProfileJpaEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null,
    var dailyCalories: Double = 0.0,
    var dailyProtein: Double = 0.0,
    var dailyCarbs: Double = 0.0,
    var dailyFats: Double = 0.0,
    var dailyFiber: Double = 0.0,
    var dailySugar: Double = 0.0,
    var breakfastPct: Double = 0.0,
    var lunchPct: Double = 0.0,
    var dinnerPct: Double = 0.0,
)
