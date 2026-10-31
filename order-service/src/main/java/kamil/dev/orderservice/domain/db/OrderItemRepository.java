package kamil.dev.orderservice.domain.db;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * OrderItemRepository
 */
public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {
}
