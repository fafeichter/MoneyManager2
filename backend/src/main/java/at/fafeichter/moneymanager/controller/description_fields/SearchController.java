package at.fafeichter.moneymanager.controller.description_fields;

import at.fafeichter.moneymanager.model.enums.description_fields.DescriptionFieldOrder;
import at.fafeichter.moneymanager.model.pdto.description_field.ExistingDescriptionFieldDto;
import at.fafeichter.moneymanager.service.description_fields.MapperService;
import at.fafeichter.moneymanager.service.description_fields.SearchService;
import at.fafeichter.moneymanager.validation.DescriptionFieldId;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@RestController("DescriptionFieldsSearchController")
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
	 * Liefert alle Beschreibungsfelder.
	 *
	 * @param order Sortierung
	 * @return Liste von {@link ExistingDescriptionFieldDto}'s
	 * @see DescriptionFieldOrder
	 */
	@GetMapping(path = "/descriptionFields")
	public List<ExistingDescriptionFieldDto> findAll(@RequestParam(required = false) DescriptionFieldOrder order) {
		return mapperService.mapAll(searchService.findAll(order));
	}

	/**
	 * Liefert ein Beschreibungsfeld mit einer bestimmten ID.
	 *
	 * @param id ID des Beschreibungsfeldes
	 * @return {@link ExistingDescriptionFieldDto}
	 */
	@GetMapping(path = "/descriptionFields/{id}")
	public ExistingDescriptionFieldDto findById(@PathVariable @DescriptionFieldId Integer id) {
		return mapperService.map(searchService.findById(id));
	}
}