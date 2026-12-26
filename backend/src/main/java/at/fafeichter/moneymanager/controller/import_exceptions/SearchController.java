package at.fafeichter.moneymanager.controller.import_exceptions;


import at.fafeichter.moneymanager.model.enums.import_exceptions.ImportExceptionOrder;
import at.fafeichter.moneymanager.model.pdto.import_exception.ExistingImportExceptionDto;
import at.fafeichter.moneymanager.service.import_exceptions.MapperService;
import at.fafeichter.moneymanager.service.import_exceptions.SearchService;
import at.fafeichter.moneymanager.validation.ImportExceptionId;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@RestController("ImportExceptionsSearchController")
@RequestMapping("/api/v1")
@Validated
public class SearchController {

	private final SearchService searchService;
	private final MapperService mapperService;

	public SearchController(SearchService searchService, MapperService mapperService) {
		this.searchService = searchService;
		this.mapperService = mapperService;
	}

	/**
	 * Liefert alle Import-Ausnahmen.
	 *
	 * @param order Sortierung
	 * @return Liste von {@link ExistingImportExceptionDto}'s
	 * @see ImportExceptionOrder
	 */
	@GetMapping(path = "/importExceptions", produces = "application/json;charset=UTF-8")
	public List<ExistingImportExceptionDto> findAll(@RequestParam(required = false) ImportExceptionOrder order) {
		return mapperService.mapAll(searchService.findAll(order));
	}

	/**
	 * Liefert eine Import-Ausnahme mit einer bestimmten ID.
	 *
	 * @param id ID der Import-Ausnahme
	 * @return {@link ExistingImportExceptionDto}
	 */
	@GetMapping(path = "/importExceptions/{id}")
	public ExistingImportExceptionDto findById(@PathVariable @ImportExceptionId Integer id) {
		return mapperService.map(searchService.findById(id));
	}
}