package at.fafeichter.moneymanager.model.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import static jakarta.persistence.GenerationType.IDENTITY;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
@Entity
@Table(name = "TURNOVER_DESCRIPTION_FIELDS")
public class DescriptionFieldEntity extends BaseEntity {

	@Id
	@GeneratedValue(strategy = IDENTITY)
	private Integer id;

	@Column
	private String value;

	@Column
	private Integer overrides;

	@Override
	public boolean equals(Object other) {
		if (this == other) return true;

		if (other == null || getClass() != other.getClass()) return false;

		DescriptionFieldEntity that = (DescriptionFieldEntity) other;

		return id.equals(that.id);
	}

	@Override
	public int hashCode() {
		return id.hashCode();
	}
}