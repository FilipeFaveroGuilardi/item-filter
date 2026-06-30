package com.github.FilipeFaveroGuilardi.apiFatherStore.model.result;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class PaginatedResult<T> {
	private List<T> items;
	private int page;
	private int totalPages;
	private long totalItems;
	private String nextPage;
	private String previousPage;
}
