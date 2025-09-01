package orderapp.OnlineFoodOrderApplication1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import orderapp.OnlineFoodOrderApplication1.entity.Food;
import orderapp.OnlineFoodOrderApplication1.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer>{

	@Query("SELECT r.food FROM Restaurant r WHERE r.id = :restaurantId")
	List<Food> findFoodByRestuarantId(@Param(value="resturantId") int id);
}
