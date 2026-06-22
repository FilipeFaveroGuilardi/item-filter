package com.github.FilipeFaveroGuilardi.apiFatherStore.controller.dto.input;

import java.util.List;

public record UpdateProductDTO(Integer id, String name, List<UpdateSuppliersDTO> suppliers) {
}
