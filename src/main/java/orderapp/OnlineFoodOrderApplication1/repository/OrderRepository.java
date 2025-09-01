package orderapp.OnlineFoodOrderApplication1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.OnlineFoodOrderApplication1.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{

}
