package ua.marchenko.fridgechef.pantry.infrastructure.web

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ua.marchenko.fridgechef.pantry.application.port.`in`.AddIngredientCommand
import ua.marchenko.fridgechef.pantry.application.port.`in`.AddIngredientInPort
import ua.marchenko.fridgechef.pantry.application.port.`in`.DeleteIngredientInPort
import ua.marchenko.fridgechef.pantry.application.port.`in`.GetPantryInPort
import ua.marchenko.fridgechef.pantry.application.port.`in`.UpdateIngredientCommand
import ua.marchenko.fridgechef.pantry.application.port.`in`.UpdateIngredientInPort
import ua.marchenko.fridgechef.pantry.domain.model.Ingredient
import java.util.UUID

@RestController
@RequestMapping("/api/pantry")
class PantryController(
    private val addIngredientInPort: AddIngredientInPort,
    private val updateIngredientInPort: UpdateIngredientInPort,
    private val deleteIngredientInPort: DeleteIngredientInPort,
    private val getPantryInPort: GetPantryInPort,
) {
    @PostMapping
    fun addIngredient(@RequestBody command: AddIngredientCommand): ResponseEntity<Ingredient> =
        throw UnsupportedOperationException("Not yet implemented")

    @PutMapping("/{id}")
    fun updateIngredient(@PathVariable id: UUID, @RequestBody command: UpdateIngredientCommand): ResponseEntity<Ingredient> =
        throw UnsupportedOperationException("Not yet implemented")

    @DeleteMapping("/{id}")
    fun deleteIngredient(@PathVariable id: UUID): ResponseEntity<Void> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping("/{id}")
    fun getIngredient(@PathVariable id: UUID): ResponseEntity<Ingredient> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping
    fun getAllIngredients(): ResponseEntity<List<Ingredient>> =
        throw UnsupportedOperationException("Not yet implemented")
}
