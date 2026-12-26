package at.fafeichter.moneymanager.controller.turnovers;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.turnover.ExistingTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.turnover.NonExistingTurnoverDto;
import at.fafeichter.moneymanager.service.turnovers.EditService;
import at.fafeichter.moneymanager.service.turnovers.MapperService;
import at.fafeichter.moneymanager.validation.TurnoverId;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.OK;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@RestController
@RequestMapping("/api/v1")
@Validated
public class EditController {

	private final EditService editService;

	private final MapperService mapperService;

	public EditController(EditService editService, MapperService mapperService) {
		this.editService = editService;
		this.mapperService = mapperService;
	}

	/**
	 * Erstellt einen Umsatz.
	 *
	 * @param turnover Umsatz
	 * @return {@link ResponseEntity}
	 */
	@PostMapping(path = "/turnovers")
	public ResponseEntity<ExistingTurnoverDto> insert(@Valid @RequestBody NonExistingTurnoverDto turnover) {
		TurnoverEntity inserted = editService.insert(mapperService.map(turnover));

		return new ResponseEntity<>(mapperService.map(inserted), OK);
	}

	/**
	 * Ändert einen Umsatz.
	 *
	 * @param turnover Umsatz
	 * @return {@link ResponseEntity}
	 */
	@PutMapping(path = "/turnovers")
	public ResponseEntity<ExistingTurnoverDto> edit(@Valid @RequestBody ExistingTurnoverDto turnover) {
		TurnoverEntity edited = editService.edit(mapperService.map(turnover));

		return new ResponseEntity<>(mapperService.map(edited), OK);
	}

	/**
	 * Löscht einen Umsatz.
	 *
	 * @param id ID des zu löschenden Umsatzes
	 * @return {@link ResponseEntity}
	 */
	@DeleteMapping(path = "/turnovers/{id}")
	public ResponseEntity<Object> delete(@PathVariable @TurnoverId Integer id) {
		editService.deleteById(id);

		return new ResponseEntity<>(OK);
	}
}