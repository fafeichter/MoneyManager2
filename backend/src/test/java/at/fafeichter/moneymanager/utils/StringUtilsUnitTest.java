package at.fafeichter.moneymanager.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static at.fafeichter.moneymanager.util.StringUtils.replaceNonAsciiCharacters;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("String Utils")
public class StringUtilsUnitTest {

	@Test
	@DisplayName("Remove Non-ASCII Characters from String")
	public void testRemoveNonAsciiCharactersFromString() {
		assertThat(replaceNonAsciiCharacters("Hello\u200e").length()).isEqualTo(5);
	}
}