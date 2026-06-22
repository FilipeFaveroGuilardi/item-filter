package com.github.FilipeFaveroGuilardi.apiFatherStore.service;

import java.util.List;
import java.util.stream.Collectors;

import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.CreateProductDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.UpdateProductDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.UpdateSuppliersDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.ProductSupplier;
import com.github.FilipeFaveroGuilardi.apiFatherStore.repository.ProductRepository;
import com.github.FilipeFaveroGuilardi.apiFatherStore.repository.ProductSupplierRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	private ProductRepository productRepository;

	@Autowired
	public ProductService(ProductRepository productRepository,
			ProductSupplierRepository productSupplierRepository) {
		this.productRepository = productRepository;
	}

	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	public List<Product> getCheapestProducts() {
		return productRepository.getCheapestProducts();
	}

	public void createProduct(CreateProductDTO createProductDTO) {
		Product newProduct = createOrGetProduct(createProductDTO);
		ProductSupplier newProductSupplier = ProductSupplier.builder()
				.price(createProductDTO.price())
				.supplierName(createProductDTO.supplierName())
				.product(newProduct)
				.build();

		newProduct.addSupplier(newProductSupplier);

		productRepository.save(newProduct);
	}

	public void updateProduct(int id, UpdateProductDTO updateProductDTO) {
		Product product = productRepository.findById(id)
		.orElseThrow(() -> new IllegalArgumentException("Product do not exists"));
			
		if (!updateProductDTO.id().equals(null) 
		&& !productRepository.existsById(updateProductDTO.id())) {
			product.setId(updateProductDTO.id());
			productRepository.deleteById(product.getId());
		}

		if (!updateProductDTO.name().equals(null)) {
			product.setProductName(updateProductDTO.name());
		}

		for (UpdateSuppliersDTO suppliersDTO : updateProductDTO.suppliers()) {
			ProductSupplier supplier = product.getSuppliers().stream()
				.filter(
					v -> suppliersDTO.id().equals(v.getId())
				).collect(Collectors.toList()).getFirst();

			if (supplier.equals(null)) continue;

			product.removeSupplier(supplier);

			if (!suppliersDTO.price().equals(null)) {
				supplier.setPrice(suppliersDTO.price());
			}

			if (!suppliersDTO.supplierName().equals(null)) {
				supplier.setSupplierName(suppliersDTO.supplierName());
			}

			product.addSupplier(supplier);
		}

		productRepository.save(product);
	}

	public void deleteProduct(int id) {
		if (productRepository.existsById(id)) {
			throw new IllegalArgumentException("id do not exists");
		}
		productRepository.deleteById(id);
	}

	private Product createOrGetProduct(CreateProductDTO dto) {
		if (productRepository.existsById(dto.id())) {
			return productRepository.findById(dto.id())
					.orElseThrow(() -> new RuntimeException("Product do not exists"));
		}

		Product newProduct = Product.builder().id(dto.id()).productName(dto.name()).build();
		return newProduct;
	}
}
