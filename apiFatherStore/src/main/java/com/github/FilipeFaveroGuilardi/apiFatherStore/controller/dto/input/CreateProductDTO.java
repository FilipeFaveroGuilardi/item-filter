package com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input;

import java.math.BigDecimal;

public record CreateProductDTO(Integer id, String name, String supplierName, BigDecimal price) {
}
