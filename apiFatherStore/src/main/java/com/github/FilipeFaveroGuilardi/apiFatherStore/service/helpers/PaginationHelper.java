package com.github.FilipeFaveroGuilardi.apiFatherStore.service.helpers;

import jakarta.servlet.http.HttpServletRequest;

import com.github.FilipeFaveroGuilardi.apiFatherStore.model.result.PaginatedResult;

import org.springframework.data.domain.Page;

public class PaginationHelper {

	public static <T> PaginatedResult BuildPaginatedResult(Page<T> page, HttpServletRequest request) {
		String baseUrl = request.getRequestURL().toString();
		String queryPrefix = "?size=" + page.getSize() + "?page=";

		int currentPageNumber = page.getNumber();
		int numberOfTotalPages = page.getTotalPages();

		String nextPageUrl = (currentPageNumber < numberOfTotalPages - 1)
			? baseUrl + queryPrefix + (currentPageNumber + 1) : null;

		String previousPageUrl = (currentPageNumber > 0)
			? baseUrl + queryPrefix + (currentPageNumber - 1) : null;

		return new PaginatedResult<>(
			page.getContent(),
			page.getNumber(),
			page.getTotalPages(),
			page.getTotalElements(),
			nextPageUrl,
			previousPageUrl
		);
	}
}
