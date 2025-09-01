package orderapp.OnlineFoodOrderApplication1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.OnlineFoodOrderApplication1.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{

}
