package at.fafeichter.moneymanager.model.pdto.description_field;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class NonExistingDescriptionFieldDto {

	@NotBlank
	private String value;

	private Integer overrides;
}