package com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output;

import java.math.BigDecimal;

public record CheapestProductResponseDTO(int id, String name, String supplierName, BigDecimal price) {
}
