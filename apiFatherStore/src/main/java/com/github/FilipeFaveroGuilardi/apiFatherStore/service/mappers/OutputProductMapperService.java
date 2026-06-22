package com.github.FilipeFaveroGuilardi.apiFatherStore.service.mappers;

import java.math.BigDecimal;

import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.CheapestProductResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.ProductsResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output.SupplierResponseDTO;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;
import com.github.FilipeFaveroGuilardi.apiFatherStore.model.ProductSupplier;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Named("OutputProductHelper")
class Helper {
	@Named("getSupplierNameFromProduct")
	public String getSupplierNameFromProduct(Product to) {
		if (to.getSuppliers().size() <= 0) {
			throw new RuntimeException("must has at least one supplier");
		}
		return to.getSuppliers().getFirst().getSupplierName();
	}
	@Named("getPriceFromProduct")
	public BigDecimal getPriceFromProduct(Product to) {
		if (to.getSuppliers().size() <= 0) {
			throw new RuntimeException("must has at least one supplier");
		}
		return to.getSuppliers().getFirst().getPrice();
	}
}

@Mapper(componentModel = "spring", uses = { Helper.class })
public interface OutputProductMapperService {

	SupplierResponseDTO mapProductSupplierToSupplierResponseDTO(ProductSupplier to);

	@Mapping(source = "productName", target = "name")
	ProductsResponseDTO mapProductToProductsResponseDTO(Product to);

	@Mapping(source = ".", target = "supplierName", qualifiedByName = { "OutputProductHelper", "getSupplierNameFromProduct" })
	@Mapping(source = ".", target = "price", qualifiedByName = { "OutputProductHelper", "getPriceFromProduct" })
	@Mapping(source = "productName", target = "name")
	CheapestProductResponseDTO mapProductToCheapestProductResponseDTO(Product to);

}
