package ua.marchenko.fridgechef.shopping.infrastructure.persistence.adapter

import org.springframework.stereotype.Component
import ua.marchenko.fridgechef.shopping.application.port.out.SaveShoppingItemPort
import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem
import ua.marchenko.fridgechef.shopping.infrastructure.persistence.mapper.ShoppingItemMapper
import ua.marchenko.fridgechef.shopping.infrastructure.persistence.repository.ShoppingItemRepository

@Component
class ShoppingPersistenceAdapter(
    private val shoppingItemRepository: ShoppingItemRepository,
    private val shoppingItemMapper: ShoppingItemMapper,
) : SaveShoppingItemPort {

    override fun save(item: ShoppingItem): ShoppingItem =
        throw UnsupportedOperationException("Not yet implemented")

    override fun saveAll(items: List<ShoppingItem>): List<ShoppingItem> =
        throw UnsupportedOperationException("Not yet implemented")
}
