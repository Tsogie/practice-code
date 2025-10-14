package net.tsogzolmaa.Ecommerce.repository;

import net.tsogzolmaa.Ecommerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
