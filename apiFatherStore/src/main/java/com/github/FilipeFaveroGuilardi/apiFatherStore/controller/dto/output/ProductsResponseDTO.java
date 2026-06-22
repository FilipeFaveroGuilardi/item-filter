package com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.output;

import java.util.List;

public record ProductsResponseDTO(int id, String name, List<SupplierResponseDTO> suppliers) {
}
