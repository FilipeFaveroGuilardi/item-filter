package com.github.FilipeFaveroGuilardi.apiFatherStore.service.mappers;

import java.math.BigDecimal;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.Product;

import org.mapstruct.Named;
import org.springframework.stereotype.Service;

@Service
@Named("OutputProductHelper")
public class ProductMapperHelper {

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
