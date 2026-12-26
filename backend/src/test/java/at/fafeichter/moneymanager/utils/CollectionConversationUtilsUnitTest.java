package at.fafeichter.moneymanager.utils;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static at.fafeichter.moneymanager.util.CollectionConversationUtils.extractField;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@ExtendWith(SpringExtension.class)
@DisplayName("Collection conversation utils")
public class CollectionConversationUtilsUnitTest {

	@Test
	@DisplayName("Extract Field from Collection")
	public void testExtractFieldFromCollection() {
		List<TurnoverEntity> turnovers = Arrays.asList(
			new TurnoverEntity().setDescription("banane"),
			new TurnoverEntity().setDescription("kiwi")
		);

		List<String> descriptions = extractField(turnovers, TurnoverEntity::getDescription);

		assertThat(descriptions).isNotEmpty();
		assertThat(descriptions).containsExactlyInAnyOrder("banane", "kiwi");
	}

	@Test
	@DisplayName("Extract Field from empty Collection")
	public void testExtractFieldFromEmptyCollection() {
		List<String> descriptions = extractField(new ArrayList<>(), TurnoverEntity::getDescription);

		assertThat(descriptions).isEmpty();
	}

	@Test
	@DisplayName("Extract Field from non-initialized Collection")
	@SuppressWarnings("ConstantConditions")
	public void testExtractFieldFromNullCollection() {
		assertThat(catchThrowable(() -> extractField(null, TurnoverEntity::getDescription)))
			.isExactlyInstanceOf(NullPointerException.class);
	}

	@Test
	@DisplayName("Extract non-initialized Field from Collection")
	public void testExtractNullFieldFromCollection() {
		assertThat(catchThrowable(() -> extractField(new ArrayList<>(), null)))
			.isExactlyInstanceOf(NullPointerException.class);
	}
}