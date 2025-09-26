package net.tsogzolmaa.Ecommerce.repository;

import net.tsogzolmaa.Ecommerce.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

}
