package ua.marchenko.fridgechef.shopping.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.shopping.application.port.`in`.GenerateShoppingListInPort
import ua.marchenko.fridgechef.shopping.application.port.out.SaveShoppingItemPort
import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem

@Service
class GenerateShoppingListUseCase(
    private val saveShoppingItemPort: SaveShoppingItemPort,
) : GenerateShoppingListInPort {
    override fun generateShoppingList(): List<ShoppingItem> =
        throw UnsupportedOperationException("Not yet implemented")
}
