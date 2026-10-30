package kamil.dev.orderservice.domain;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * OrderItemRepository
 */
public interface OrderItemRepository extends JpaRepository<OrderItemEntity, Long> {
}
