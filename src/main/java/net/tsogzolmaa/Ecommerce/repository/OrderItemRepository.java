package net.tsogzolmaa.Ecommerce.repository;

import net.tsogzolmaa.Ecommerce.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
