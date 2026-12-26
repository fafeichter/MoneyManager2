package at.fafeichter.moneymanager.model.pdto.error;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@Accessors(chain = true)
public class ErrorsDto {

	private List<ErrorDto> errors;
	private Integer size;

	public ErrorsDto() {
		this.errors = new ArrayList<>();
	}

	public ErrorsDto(@NonNull List<ErrorDto> errors) {
		this.errors = errors;
	}

	/**
	 * Fügt {@link ErrorsDto}'s zur Liste der {@link ErrorsDto}'s hinzu.
	 *
	 * @param errors {@link ErrorsDto}'s
	 * @return <code>this</code>
	 */
	public ErrorsDto addErrors(ErrorDto... errors) {
		this.errors.addAll(Arrays.asList(errors));
		return this;
	}

	/**
	 * Liefert die Anzahl der {@link ErrorsDto}'s.
	 *
	 * @return Anzahl der {@link ErrorsDto}'s
	 */
	public Integer getSize() {
		return errors.size();
	}
}