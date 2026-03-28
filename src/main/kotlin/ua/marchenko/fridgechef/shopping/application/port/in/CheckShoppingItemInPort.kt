package ua.marchenko.fridgechef.shopping.application.port.`in`

import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem
import java.util.UUID

interface CheckShoppingItemInPort {
    fun checkShoppingItem(id: UUID, checked: Boolean): ShoppingItem
}
