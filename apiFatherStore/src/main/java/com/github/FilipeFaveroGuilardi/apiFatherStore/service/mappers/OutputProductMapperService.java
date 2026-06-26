package com.github.FilipeFaveroGuilardi.apiFatherStore.service.mappers;

import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.CheapestProductResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.ProductsResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.SupplierResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.ProductSupplier;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;



@Mapper(componentModel = "spring", uses = { ProductMapperHelper.class })
public interface OutputProductMapperService {

	SupplierResponseDTO mapProductSupplierToSupplierResponseDTO(ProductSupplier to);

	@Mapping(source = "productName", target = "name")
	ProductsResponseDTO mapProductToProductsResponseDTO(Product to);

	@Mapping(source = ".", target = "supplierName", qualifiedByName = { "OutputProductHelper", "getSupplierNameFromProduct" })
	@Mapping(source = ".", target = "price", qualifiedByName = { "OutputProductHelper", "getPriceFromProduct" })
	@Mapping(source = "productName", target = "name")
	CheapestProductResponseDTO mapProductToCheapestProductResponseDTO(Product to);

}
