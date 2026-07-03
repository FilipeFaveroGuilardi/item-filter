package com.github.FilipeFaveroGuilardi.apiFatherStore.service;

import java.util.List;
import java.util.Objects;

import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.CreateProductDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.UpdateProductDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.UpdateSuppliersDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.ProductSupplier;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.ProductCreationException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.exceptions.ProductNotFoundException;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.specifications.ProductSpecification;
import com.github.FilipeFaveroGuilardi.apiFatherStore.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	private ProductSupplierService productSupplierService;
	private ProductRepository productRepository;

	@Autowired
	public ProductService(ProductSupplierService productSupplierService, ProductRepository productRepository) {
		this.productSupplierService = productSupplierService;
		this.productRepository = productRepository;
	}

	public Page<Product> getAllProductsApplyingPagination(int numberOfPages, int pageOffset) {
		Pageable pageable = PageRequest.of(pageOffset, numberOfPages);
		return productRepository.findAll(pageable);
	}

	public Page<Product> searchThroughAllProductsApplyingPagination(int numberOfPages, int pageOffset, String productName, String supplierName) {
		Pageable pageable = PageRequest.of(pageOffset, numberOfPages);
		Specification<Product> specification = ProductSpecification.getPredicate(productName, supplierName);
		return productRepository.findAll(specification, pageable);
	}

	public Page<Product> getCheapestProductsApplyingPagination(int numberOfPages, int pageOffset) {
		Pageable pageable = PageRequest.of(pageOffset, numberOfPages);
		return productRepository.getCheapestProducts(pageable);
	}

	public Page<Product> searchThroughCheapestProductsApplyingPagination(int numberOfPages, int pageOffset, String productName, String supplierName) {
		Pageable pageable = PageRequest.of(pageOffset, numberOfPages);
		Specification<Product> specification = ProductSpecification.getPredicate(productName, supplierName);
		return productRepository.getCheapestProducts(specification, pageable);
	}

	public void createProduct(CreateProductDTO createProductDTO) {
		Product newProduct = createOrGetProduct(createProductDTO);
		productSupplierService.createProductSupplier
			(newProduct, createProductDTO.name(), createProductDTO.price());

		productRepository.save(newProduct);
	}

	public void updateProduct(int id, UpdateProductDTO updateProductDTO) {
		Product product = findProductOrThrowProductNotFoundException(id);
		updateProductNameIfPresent(product, updateProductDTO.name());
		updateProductSuppliers(product, updateProductDTO.suppliers());
		productRepository.save(product);
	}

	public void deleteProduct(int id) {
		if (productRepository.existsById(id))
			throw new ProductNotFoundException(id);
		
		productRepository.deleteById(id);
	}

	private void updateProductSuppliers(Product product, List<UpdateSuppliersDTO> suppliersDTO) {
		for (UpdateSuppliersDTO updateDTO : suppliersDTO) {
			int id = updateDTO.id();
			ProductSupplier supplierInProduct = productSupplierService.findSupplierInProduct(product, id);

			if (Objects.isNull(supplierInProduct)) continue;

			productSupplierService.updateSupplier(updateDTO, supplierInProduct);
		}
	}

	private Product findProductOrThrowProductNotFoundException(int id) {
		return productRepository.findById(id)
				.orElseThrow(() -> new ProductNotFoundException(id));
	}

	private void updateProductNameIfPresent(Product product, String name) {
		if (product.getProductName() == name)
			throw new ProductCreationException("Invalid name", "Trying to pass the same name to product");
		if (Objects.isNull(name))
			return;

		product.setProductName(name);
	}

	private Product createOrGetProduct(CreateProductDTO dto) {
		int id = dto.id();

		if (productRepository.existsById(id)) {
			return findProductOrThrowProductNotFoundException(id);
		}

		Product newProduct = Product.builder().id(id).productName(dto.name()).build();
		return newProduct;
	}

}
