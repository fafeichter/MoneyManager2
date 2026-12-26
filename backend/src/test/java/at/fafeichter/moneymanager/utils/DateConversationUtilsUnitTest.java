package at.fafeichter.moneymanager.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static at.fafeichter.moneymanager.util.DateConversationUtils.createLocalDateTime;
import static at.fafeichter.moneymanager.util.DateConversationUtils.localDateTimeToDate;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@DisplayName("Date conversation utils")
public class DateConversationUtilsUnitTest {

	@Test
	@DisplayName("Convert LocalDateTime to Date")
	public void testConvertLocalDateTimeToDate() {
		long now = System.currentTimeMillis();

		LocalDateTime date = createLocalDateTime(now);

		assertThat(now).isEqualTo(localDateTimeToDate(date).getTime());
	}

	@Test
	@DisplayName("Convert non-initialized LocalDateTime to Date")
	@SuppressWarnings("ConstantConditions")
	public void testConvertNullLocalDateTimeToDate() {
		assertThat(catchThrowable(() -> localDateTimeToDate(null)))
			.isExactlyInstanceOf(NullPointerException.class);
	}

	@Test
	@DisplayName("Create LocalDateTime from Unix-Timestamp")
	public void testConvertUnixTimestampToLocalDateTime() {
		long now = System.currentTimeMillis();

		LocalDateTime date = createLocalDateTime(now);

		assertThat(now).isEqualTo(localDateTimeToDate(date).getTime());
	}

	@Test
	@DisplayName("Create LocalDateTime from non-initialized Unix-Timestamp")
	public void testConvertNullUnixTimestampToLocalDateTime() {
		assertThat(catchThrowable(() -> createLocalDateTime(null)))
			.isExactlyInstanceOf(NullPointerException.class);
	}
}