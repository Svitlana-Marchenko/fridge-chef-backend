package ua.marchenko.fridgechef.shopping.application.port.out

import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem

interface SaveShoppingItemPort {
    fun save(item: ShoppingItem): ShoppingItem
    fun saveAll(items: List<ShoppingItem>): List<ShoppingItem>
}
