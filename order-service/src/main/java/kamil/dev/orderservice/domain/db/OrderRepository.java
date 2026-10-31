package kamil.dev.orderservice.domain.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * OrderRepository
 */
@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
}
