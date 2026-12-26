package at.fafeichter.moneymanager.util;

import lombok.NonNull;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class DateConversationUtils {

	/**
	 * Konvertiert ein {@link LocalDateTime} in ein {@link Date}.
	 *
	 * @param date {@link LocalDateTime}
	 * @return {@link Date}
	 */
	public static Date localDateTimeToDate(@NonNull LocalDateTime date) {
		return Date.from(date.atZone(ZoneId.systemDefault()).toInstant());
	}

	/**
	 * Erstellt ein {@link LocalDateTime} aus dem gegebenen Unix-Timestamp.
	 *
	 * @param millis Unix-Timestamp als {@link Long}
	 * @return {@link LocalDateTime}
	 */
	public static LocalDateTime createLocalDateTime(@NonNull Long millis) {
		return LocalDateTime.ofInstant(Instant.ofEpochMilli(millis), ZoneId.systemDefault());
	}
}