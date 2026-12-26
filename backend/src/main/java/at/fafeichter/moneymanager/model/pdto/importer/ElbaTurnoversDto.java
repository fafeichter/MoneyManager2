package at.fafeichter.moneymanager.model.pdto.importer;

import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;

@NoArgsConstructor
public class ElbaTurnoversDto extends ArrayList<ElbaTurnoverDto> {

	public ElbaTurnoversDto(Collection<? extends ElbaTurnoverDto> elbaTurnover) {
		super(elbaTurnover);
	}
}