package com.github.FilipeFaveroGuilardi.apiFatherStore.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "products")
public class Product {
	@Id
	@Setter
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "product_id")
	private Integer id;

	@Setter
	@Column(name = "product_name")
	private String productName;

	@OneToMany(mappedBy = "product", cascade = CascadeType.PERSIST)
	private List<ProductSupplier> suppliers;

	public void addSupplier(ProductSupplier supplier) {
		suppliers.add(supplier);
	}

	public void removeSupplier(ProductSupplier supplier) {
		suppliers.remove(supplier);
	}
}
