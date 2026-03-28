package ua.marchenko.fridgechef.nutrition.domain.model

import java.util.UUID

data class UserProfile(
    val id: UUID,
    val dailyCalories: Double,
    val dailyProtein: Double,
    val dailyCarbs: Double,
    val dailyFats: Double,
    val dailyFiber: Double,
    val dailySugar: Double,
    val breakfastPct: Double,
    val lunchPct: Double,
    val dinnerPct: Double,
)
