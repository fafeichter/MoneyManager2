package at.fafeichter.moneymanager.model.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import static jakarta.persistence.GenerationType.IDENTITY;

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
	public boolean equals(Object o) {
		if (this == o) return true;

		if (o == null || getClass() != o.getClass()) return false;

		DescriptionFieldEntity that = (DescriptionFieldEntity) o;

		return id.equals(that.id);
	}

	@Override
	public int hashCode() {
		return id.hashCode();
	}
}