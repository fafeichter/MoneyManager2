package at.fafeichter.moneymanager.model.pdto.importer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ElbaImportSummaryDto implements Serializable {

	private Integer countImported;
	private Integer countExceptions;
	private Integer countDuplicates;
}