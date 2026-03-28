package ua.marchenko.fridgechef.shopping.application.port.`in`

import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem

interface GenerateShoppingListInPort {
    fun generateShoppingList(): List<ShoppingItem>
}
