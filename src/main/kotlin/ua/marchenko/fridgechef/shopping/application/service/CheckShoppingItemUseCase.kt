package ua.marchenko.fridgechef.shopping.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.shopping.application.port.`in`.CheckShoppingItemInPort
import ua.marchenko.fridgechef.shopping.application.port.out.SaveShoppingItemPort
import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem
import java.util.UUID

@Service
class CheckShoppingItemUseCase(
    private val saveShoppingItemPort: SaveShoppingItemPort,
) : CheckShoppingItemInPort {
    override fun checkShoppingItem(id: UUID, checked: Boolean): ShoppingItem =
        throw UnsupportedOperationException("Not yet implemented")
}
