package com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input;

import java.math.BigDecimal;

public record UpdateSuppliersDTO(Integer id, String supplierName, BigDecimal price) {
}
