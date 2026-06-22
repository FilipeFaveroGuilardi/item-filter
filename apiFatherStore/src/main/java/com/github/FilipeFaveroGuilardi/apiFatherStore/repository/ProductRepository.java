package com.github.FilipeFaveroGuilardi.apiFatherStore.repository;

import java.util.List;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Integer> {
@Query("""
SELECT p FROM Product p 
JOIN p.suppliers s 
WHERE s.price = (
	SELECT MIN(sub_s.price)
	FROM ProductSupplier sub_s
	WHERE sub_s.product = p
)
ORDER BY p.id
""")
	List<Product> getCheapestProducts();
}
