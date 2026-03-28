package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.nutrition.infrastructure.persistence.entity.UserProfileJpaEntity
import java.util.UUID

interface UserProfileRepository : JpaRepository<UserProfileJpaEntity, UUID>
