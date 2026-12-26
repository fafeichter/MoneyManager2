package at.fafeichter.moneymanager.model.pdto.description_field;

import at.fafeichter.moneymanager.validation.DescriptionFieldId;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class ExistingDescriptionFieldDto extends NonExistingDescriptionFieldDto {

	@NotNull
	@DescriptionFieldId
	private Integer id;

	@NotNull
	@PastOrPresent
	private LocalDateTime createdAt;

	@PastOrPresent
	private LocalDateTime updatedAt;
}