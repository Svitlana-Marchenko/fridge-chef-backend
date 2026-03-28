package ua.marchenko.fridgechef.shopping.infrastructure.persistence.mapper

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem
import ua.marchenko.fridgechef.shopping.infrastructure.persistence.entity.ShoppingItemJpaEntity

@Component
class ShoppingItemMapper {

    fun toDomain(entity: ShoppingItemJpaEntity): ShoppingItem =
        throw UnsupportedOperationException("Not yet implemented")

    fun toEntity(domain: ShoppingItem): ShoppingItemJpaEntity =
        throw UnsupportedOperationException("Not yet implemented")
}
