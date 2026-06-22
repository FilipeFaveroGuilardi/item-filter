package com.github.FilipeFaveroGuilardi.apiFatherStore.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name = "products_supliers")
public class ProductSupplier {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "suplier_id")
	private int id;

	@Column(name = "product_price")
	private BigDecimal price;

	@Column(name = "product_enterprise")
	private String supplierName;

	@ManyToOne
	@JoinColumn(name = "product_label_id")
	private Product product;
}
