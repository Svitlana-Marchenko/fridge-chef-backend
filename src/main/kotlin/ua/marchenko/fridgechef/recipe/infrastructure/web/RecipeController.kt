package ua.marchenko.fridgechef.recipe.infrastructure.web

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ua.marchenko.fridgechef.recipe.application.port.`in`.CreateRecipeCommand
import ua.marchenko.fridgechef.recipe.application.port.`in`.CreateRecipeInPort
import ua.marchenko.fridgechef.recipe.application.port.`in`.DeleteRecipeInPort
import ua.marchenko.fridgechef.recipe.application.port.`in`.GetRecipesInPort
import ua.marchenko.fridgechef.recipe.application.port.`in`.UpdateRecipeCommand
import ua.marchenko.fridgechef.recipe.application.port.`in`.UpdateRecipeInPort
import ua.marchenko.fridgechef.recipe.domain.model.Recipe
import java.util.UUID

@RestController
@RequestMapping("/api/recipes")
class RecipeController(
    private val createRecipeInPort: CreateRecipeInPort,
    private val updateRecipeInPort: UpdateRecipeInPort,
    private val deleteRecipeInPort: DeleteRecipeInPort,
    private val getRecipesInPort: GetRecipesInPort,
) {
    @PostMapping
    fun createRecipe(@RequestBody command: CreateRecipeCommand): ResponseEntity<Recipe> =
        throw UnsupportedOperationException("Not yet implemented")

    @PutMapping("/{id}")
    fun updateRecipe(@PathVariable id: UUID, @RequestBody command: UpdateRecipeCommand): ResponseEntity<Recipe> =
        throw UnsupportedOperationException("Not yet implemented")

    @DeleteMapping("/{id}")
    fun deleteRecipe(@PathVariable id: UUID): ResponseEntity<Void> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping("/{id}")
    fun getRecipe(@PathVariable id: UUID): ResponseEntity<Recipe> =
        throw UnsupportedOperationException("Not yet implemented")

    @GetMapping
    fun getAllRecipes(): ResponseEntity<List<Recipe>> =
        throw UnsupportedOperationException("Not yet implemented")
}
