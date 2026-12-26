package at.fafeichter.moneymanager.controller.importer;

import at.fafeichter.moneymanager.model.pdto.importer.ElbaImportSummaryDto;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoversDto;
import at.fafeichter.moneymanager.service.importer.ElbaImportService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static at.fafeichter.moneymanager.util.CustomMediaType.APPLICATION_CSV_VALUE;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * REST-Controller für den Import der Umsätze aus ELBA.
 */

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@RestController
@RequestMapping("/api/v1")
public class ElbaImportController {

	private final ElbaImportService elbaImportService;

	public ElbaImportController(ElbaImportService elbaImportService) {
		this.elbaImportService = elbaImportService;
	}

	/**
	 * Importiert die Umsätze aus ELBA.
	 *
	 * @param elbaTurnoversDto Umsätze aus ELBA
	 * @return {@link ElbaImportSummaryDto}
	 */
	@PostMapping(path = "/import", consumes = APPLICATION_CSV_VALUE, produces = APPLICATION_JSON_VALUE)
	public ElbaImportSummaryDto importTurnovers(@RequestBody ElbaTurnoversDto elbaTurnoversDto) {
		elbaImportService.transformDescriptions(elbaTurnoversDto);

		Integer exceptions = elbaImportService.removeExceptions(elbaTurnoversDto);
		Integer duplicates = elbaImportService.removeDuplicates(elbaTurnoversDto);
		Integer imported = elbaImportService.save(elbaTurnoversDto);

		return new ElbaImportSummaryDto()
			.setCountExceptions(exceptions)
			.setCountDuplicates(duplicates)
			.setCountImported(imported);
	}
}