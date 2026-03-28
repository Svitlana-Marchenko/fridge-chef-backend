package ua.marchenko.fridgechef.shopping.application.service

import org.springframework.stereotype.Service
import ua.marchenko.fridgechef.shopping.application.port.`in`.SyncShoppingToPantryInPort
import ua.marchenko.fridgechef.shopping.application.port.out.SaveShoppingItemPort

@Service
class SyncShoppingToPantryUseCase(
    private val saveShoppingItemPort: SaveShoppingItemPort,
) : SyncShoppingToPantryInPort {
    override fun syncShoppingToPantry() {
        throw UnsupportedOperationException("Not yet implemented")
    }
}
