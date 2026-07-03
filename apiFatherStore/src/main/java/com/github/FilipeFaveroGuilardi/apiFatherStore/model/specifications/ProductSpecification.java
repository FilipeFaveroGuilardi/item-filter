package com.github.FilipeFaveroGuilardi.apiFatherStore.model.specifications;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.criteria.Predicate;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;

import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {
	public static Specification<Product> getPredicate(String productName, String supplierName) {
		return (root, query, builder) -> {
			List<Predicate> predicates = new ArrayList<>();

			if(productName != null) {
				predicates.add(builder.equal(root.get("productName"), productName));
			}

			if(supplierName != null) {
				predicates.add(builder.equal(root.get("supplierName"), supplierName));
			}

			return builder.and(predicates.toArray(new Predicate[0]));
		};
	}
	
}
