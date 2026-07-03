package com.github.FilipeFaveroGuilardi.apiFatherStore.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.websocket.server.PathParam;

import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.CreateProductDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input.UpdateProductDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.CheapestProductResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.ProductsResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.constants.PaginationConstants;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.result.PaginatedResult;
import com.github.FilipeFaveroGuilardi.apiFatherStore.service.ProductService;
import com.github.FilipeFaveroGuilardi.apiFatherStore.service.helpers.PaginationHelper;
import com.github.FilipeFaveroGuilardi.apiFatherStore.service.mappers.OutputProductMapperService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
	private final int BASE_PAGINATION_PARAM_COUNT = 2;

	private ProductService productService;
	private OutputProductMapperService outputProductMapperService;

	@Autowired
	public ProductController(ProductService productService, OutputProductMapperService outputProductMapperService) {
		this.productService = productService;
		this.outputProductMapperService = outputProductMapperService;
	}

	@GetMapping("/")
	public ResponseEntity<PaginatedResult<ProductsResponseDTO>> getAllProducts(
		@RequestParam(defaultValue = "0") int pageOffset,
		@RequestParam(defaultValue = "" + PaginationConstants.DEFAULT_NUMBER_OF_PAGES) int numberOfPages,
		@RequestParam(defaultValue = "", required = false) String productName,
		@RequestParam(defaultValue = "", required = false) String supplierName,
		HttpServletRequest httpServletRequest
	) {
		Page<ProductsResponseDTO> products = productService
			.getAllProductsApplyingPagination(numberOfPages, pageOffset)
			.map(outputProductMapperService::mapProductToProductsResponseDTO);

		if (httpServletRequest.getParameterMap().size() > BASE_PAGINATION_PARAM_COUNT) {
			products = productService
				.searchThroughAllProductsApplyingPagination(
					numberOfPages, 
					pageOffset,
					productName,
					supplierName
				)
				.map(outputProductMapperService::mapProductToProductsResponseDTO);
		} 

		PaginatedResult<ProductsResponseDTO> paginatedResult = PaginationHelper
			.BuildPaginatedResult(products, httpServletRequest);

		return ResponseEntity.ok(paginatedResult);
	}

	@GetMapping("/cheapest-products")
	public ResponseEntity<PaginatedResult<CheapestProductResponseDTO>> getCheapestsProducts(
		@RequestParam(defaultValue = "0") int pageOffset,
		@RequestParam(defaultValue = "" + PaginationConstants.DEFAULT_NUMBER_OF_PAGES) int numberOfPages,
		@RequestParam(defaultValue = "", required = false) String productName,
		@RequestParam(defaultValue = "", required = false) String supplierName,
		HttpServletRequest httpServletRequest
	) {
		Page<CheapestProductResponseDTO> products = productService
			.getCheapestProductsApplyingPagination(numberOfPages, pageOffset)
			.map(outputProductMapperService::mapProductToCheapestProductResponseDTO);

		if (httpServletRequest.getParameterMap().size() > BASE_PAGINATION_PARAM_COUNT) {
			products = productService
				.searchThroughCheapestProductsApplyingPagination(
					numberOfPages,
					pageOffset,
					productName,
					supplierName
				)
				.map(outputProductMapperService::mapProductToCheapestProductResponseDTO);
		}

		PaginatedResult<CheapestProductResponseDTO> paginatedResult = PaginationHelper
			.BuildPaginatedResult(products, httpServletRequest);

		return ResponseEntity.ok(paginatedResult);
	}

	@PostMapping("/")
	public ResponseEntity<Void> createProduct(@RequestBody CreateProductDTO createProductDTO) {
		productService.createProduct(createProductDTO);
		return ResponseEntity.status(201).build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<Void> updateProduct(@RequestBody UpdateProductDTO updateProductDTO,
			@PathParam(value = "id") int id) {
		productService.updateProduct(id, updateProductDTO);
		return ResponseEntity.ok(null);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathParam(value = "id") int id) {
		productService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}
}
