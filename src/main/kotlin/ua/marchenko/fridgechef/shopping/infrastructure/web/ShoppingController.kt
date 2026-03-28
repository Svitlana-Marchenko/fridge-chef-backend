package ua.marchenko.fridgechef.shopping.infrastructure.web

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import ua.marchenko.fridgechef.shopping.application.port.`in`.CheckShoppingItemInPort
import ua.marchenko.fridgechef.shopping.application.port.`in`.GenerateShoppingListInPort
import ua.marchenko.fridgechef.shopping.application.port.`in`.SyncShoppingToPantryInPort
import ua.marchenko.fridgechef.shopping.domain.model.ShoppingItem
import java.util.UUID

@RestController
@RequestMapping("/api/shopping")
class ShoppingController(
    private val generateShoppingListInPort: GenerateShoppingListInPort,
    private val checkShoppingItemInPort: CheckShoppingItemInPort,
    private val syncShoppingToPantryInPort: SyncShoppingToPantryInPort,
) {
    @PostMapping("/generate")
    fun generateShoppingList(): ResponseEntity<List<ShoppingItem>> =
        throw UnsupportedOperationException("Not yet implemented")

    @PatchMapping("/{id}/check")
    fun checkShoppingItem(@PathVariable id: UUID, @RequestParam checked: Boolean): ResponseEntity<ShoppingItem> =
        throw UnsupportedOperationException("Not yet implemented")

    @PostMapping("/sync")
    fun syncShoppingToPantry(): ResponseEntity<Void> =
        throw UnsupportedOperationException("Not yet implemented")
}
