package ua.marchenko.fridgechef.shopping.infrastructure.persistence.repository

import org.springframework.data.jpa.repository.JpaRepository
import ua.marchenko.fridgechef.shopping.infrastructure.persistence.entity.ShoppingItemJpaEntity
import java.util.UUID

interface ShoppingItemRepository : JpaRepository<ShoppingItemJpaEntity, UUID>
