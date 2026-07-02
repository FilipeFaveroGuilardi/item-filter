package com.github.FilipeFaveroGuilardi.apiFatherStore.repository;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

public interface ProductRepository extends JpaRepository<Product, Integer>, JpaSpecificationExecutor<Product> {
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
	Page<Product> getCheapestProducts(Pageable pageable);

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
	Page<Product> getCheapestProducts(Specification<Product> specification, Pageable pageable);

}
