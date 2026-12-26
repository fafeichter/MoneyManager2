package at.fafeichter.moneymanager.model.pdto.import_exception;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class NonExistingImportExceptionDto {

	@NotBlank
	private String value;
}