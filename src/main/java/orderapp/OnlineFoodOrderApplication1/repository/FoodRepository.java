package orderapp.OnlineFoodOrderApplication1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import orderapp.OnlineFoodOrderApplication1.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Integer>{

}
