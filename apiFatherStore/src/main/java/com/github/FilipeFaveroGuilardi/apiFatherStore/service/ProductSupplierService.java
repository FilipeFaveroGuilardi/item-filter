package com.github.FilipeFaveroGuilardi.apiFatherStore.service;

import java.math.BigDecimal;
import java.util.Objects;

import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.UpdateSuppliersDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.ProductSupplier;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.ProductNotFoundException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.SupplierNotFoundException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.repository.ProductRepository;
import com.github.FilipeFaveroGuilardi.apiFatherStore.repository.ProductSupplierRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductSupplierService {
	private ProductSupplierRepository productSupplierRepository;
	private ProductRepository productRepository;

	@Autowired
	public ProductSupplierService(ProductSupplierRepository productSupplierRepository,
			ProductRepository productRepository) {
		this.productSupplierRepository = productSupplierRepository;
		this.productRepository = productRepository;
	}

	public void createProductSupplier(Product parent, String name, BigDecimal price) {
		ProductSupplier newProductSupplier = ProductSupplier.builder()
				.price(price)
				.supplierName(name)
				.product(parent)
				.build();

		parent.addSupplier(newProductSupplier);
	}


	public ProductSupplier findSupplierInProduct(Product product, int id) {
		return product.getSuppliers().stream().filter(
				s -> s.getId() == id).findFirst().orElse(null);
	}

	public ProductSupplier findProductById(int id) {
		return findSupplierOrThrowSupplierNotFoundException(id);
	}

	public void deleteProductSupplier(int id) {
		ProductSupplier supplier = findProductById(id);
		Product product = supplier.getProduct();
		detachSupplierFromProduct(supplier, product);
		productSupplierRepository.delete(supplier);
	}

	public void updateSupplier(UpdateSuppliersDTO dto, ProductSupplier supplier) {
		if (!Objects.isNull(dto.price()) || !dto.price().equals(supplier.getPrice()))
			supplier.setPrice(dto.price());
		if (!Objects.isNull(dto.supplierName())
				|| !dto.supplierName().equalsIgnoreCase(supplier.getSupplierName()))
			supplier.setSupplierName(dto.supplierName());
		productSupplierRepository.save(supplier);
	}

	private ProductSupplier findSupplierOrThrowSupplierNotFoundException(int id) {
		return productSupplierRepository.findById(id).orElseThrow(() -> new SupplierNotFoundException(id));
	}

	private void detachSupplierFromProduct(ProductSupplier supplier, Product product) {
		product.removeSupplier(supplier);
		supplier.setProduct(null);

		productRepository.save(product);
	}
}
