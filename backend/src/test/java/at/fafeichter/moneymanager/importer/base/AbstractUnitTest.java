package at.fafeichter.moneymanager.importer.base;

import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;

import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
import java.util.List;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
public class AbstractUnitTest {

	protected static final int ELBA_IMPORT_EXPECTED_COUNT_IMPORTED = 23;
	protected static final int ELBA_IMPORT_EXPECTED_COUNT_EXCEPTIONS = 9;
	protected static final int ELBA_IMPORT_EXPECTED_COUNT_DUPLICATES = 2;

	protected static final int ELBA_IMPORT_EXPECTED_COUNT_PARSED = ELBA_IMPORT_EXPECTED_COUNT_IMPORTED + ELBA_IMPORT_EXPECTED_COUNT_EXCEPTIONS + ELBA_IMPORT_EXPECTED_COUNT_DUPLICATES;

	protected final List<ImportExceptionEntity> testImportExceptions = Arrays.asList(
		new ImportExceptionEntity()
			.setValue("Übertrag"),
		new ImportExceptionEntity()
			.setValue("Online Sparen Auszahlung"),
		new ImportExceptionEntity()
			.setValue("Zahlungsreferenz: Übertrag"));

	protected final List<TurnoverEntity> testTurnovers = Arrays.asList(
		new TurnoverEntity()
			.setDescription("Verwendungszweck: CAFE LINDENHOF LINZ 4020 Zahlungsreferenz: POS 4,60 AT K2 28.02. 08:24 Kartenzahlung mit Kartenfolge-Nr.: 2")
			.setDate(LocalDate.of(2025, Month.MARCH, 3))
			.setAmount(-4.6),
		new TurnoverEntity()
			.setDescription("ONLINE BANKING VOM 02.03 UM 17:26 Empfänger: Radwerkstatt Pichlinger OG Zahlungsreferenz: Rechnungsnummer: 2025-0187 IBAN Empfänger: AT422032000048216093 BIC Empfänger: ASPKAT2LXXX Empfänger: Hafnerstraße 131 4020 Linz an der Donau")
			.setDate(LocalDate.of(2025, Month.MARCH, 3))
			.setAmount(-148.9));
}