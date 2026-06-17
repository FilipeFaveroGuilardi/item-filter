package com.github.FilipeFaveroGuilardi.apiFatherStore.repository;

import java.util.Set;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Integer> {
@Query("""
SELECT Product FROM products AS p 
INNER JOIN ProductSupplier s ON p.product_id = s.product_label_id 
WHERE s.product_price = (
	SELECT MIN(sub_s.product_price)
	FROM products_supliers sub_s
	WHERE sub_s.product_label_id = p.product_id
)
ORDER BY p.product_id
""")
	Set<Product> getProductsByMinimumPrice();
}
