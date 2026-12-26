package at.fafeichter.moneymanager.service.importer;

import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoversDto;
import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Currency;
import java.util.List;

import static at.fafeichter.moneymanager.util.StringUtils.replaceNonAsciiCharacters;
import static java.time.format.DateTimeFormatter.ofPattern;
import static java.time.format.ResolverStyle.STRICT;

/**
 * Service für das Parsen der CSV-Daten aus ELBA.
 */

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@Service
@Slf4j
public class ElbaCsvConversationService {

	private static final char ELBA_CSV_SEPARATOR = ';';

	private static final String EUROPEAN_DATE_FORMAT = "dd.MM.uuuu";
	private static final String EUROPEAN_DATE_TIME_WITH_MILLIS_FORMAT = "dd.MM.uuuu HH:mm:ss:SSS";

	private static final DateTimeFormatter DATE_FORMATTER = ofPattern(EUROPEAN_DATE_FORMAT).withResolverStyle(STRICT);
	private static final DateTimeFormatter DATE_TIME_FORMATTER = ofPattern(EUROPEAN_DATE_TIME_WITH_MILLIS_FORMAT).withResolverStyle(STRICT);

	/**
	 * Parst die CSV-Daten aus ELBA.
	 *
	 * @param input CSV-Daten aus ELBA.
	 * @return {@link ElbaTurnoversDto}
	 * @throws IOException im Fehlerfall
	 */
	public ElbaTurnoversDto parseCsv(InputStream input) throws IOException {
		ElbaTurnoversDto elbaTurnoversDto = new ElbaTurnoversDto();

		CSVParser parser = new CSVParserBuilder().withSeparator(ELBA_CSV_SEPARATOR).build();

		List<String[]> rows;
		try (CSVReader reader = new CSVReaderBuilder(new InputStreamReader(input)).withCSVParser(parser).build()) {
			rows = reader.readAll();
		} catch (CsvException | IOException exception) {
			String errorMessage = "Fehler beim Einlesen der CSV-Daten";

			log.error(errorMessage, exception);

			throw new IOException(errorMessage, exception);
		}

		if (rows != null) {
			for (String[] row : rows) {
				// 04.03.2025 | "HOFER DANKT  4107  K2   03.03. 17:48" | 03.03.2025 | -38,72 | EUR | 03.03.2025 18:21:09:476
				// Datum | Beschreibung | Valuta | Wert | Währung | Druckdatum
				elbaTurnoversDto.add(new ElbaTurnoverDto()
					.setDate(LocalDate.parse(replaceNonAsciiCharacters(row[0]), DATE_FORMATTER))
					.setDescription(row[1])
					.setValuta(LocalDate.parse(row[2], DATE_FORMATTER))
					.setAmount(Double.parseDouble(row[3].replace(',', '.')))
					.setCurrency(Currency.getInstance(row[4]))
					.setPrintDate(LocalDateTime.parse(row[5], DATE_TIME_FORMATTER)));
			}
		}

		return elbaTurnoversDto;
	}
}