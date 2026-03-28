package ua.marchenko.fridgechef.nutrition.infrastructure.persistence.mapper

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.nutrition.domain.model.UserProfile
import ua.marchenko.fridgechef.nutrition.infrastructure.persistence.entity.UserProfileJpaEntity

@Component
class UserProfileMapper {

    fun toDomain(entity: UserProfileJpaEntity): UserProfile =
        throw UnsupportedOperationException("Not yet implemented")

    fun toEntity(domain: UserProfile): UserProfileJpaEntity =
        throw UnsupportedOperationException("Not yet implemented")
}
