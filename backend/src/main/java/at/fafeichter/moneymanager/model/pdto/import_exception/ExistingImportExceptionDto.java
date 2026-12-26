package at.fafeichter.moneymanager.model.pdto.import_exception;

import at.fafeichter.moneymanager.validation.ImportExceptionId;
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
public class ExistingImportExceptionDto extends NonExistingImportExceptionDto {

	@NotNull
	@ImportExceptionId
	private Integer id;

	@NotNull
	@PastOrPresent
	private LocalDateTime createdAt;

	@PastOrPresent
	private LocalDateTime updatedAt;
}