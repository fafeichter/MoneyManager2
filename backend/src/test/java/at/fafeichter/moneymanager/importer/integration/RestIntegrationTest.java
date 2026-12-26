package at.fafeichter.moneymanager.importer.integration;

import at.fafeichter.moneymanager.model.jpa.ImportExceptionEntity;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaImportSummaryDto;
import at.fafeichter.moneymanager.repository.ImportExceptionRepository;
import at.fafeichter.moneymanager.repository.TurnoverRepository;
import at.fafeichter.moneymanager.test.base.AbstractIntegrationTest;
import at.fafeichter.moneymanager.util.CustomMediaType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import tools.jackson.core.type.TypeReference;

import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@DisplayName("Importer REST API")
class RestIntegrationTest extends AbstractIntegrationTest {

	private static final int ELBA_IMPORT_EXPECTED_COUNT_IMPORTED = 23;
	private static final int ELBA_IMPORT_EXPECTED_COUNT_EXCEPTIONS = 9;
	private static final int ELBA_IMPORT_EXPECTED_COUNT_DUPLICATES = 2;
	private static final int ELBA_IMPORT_EXPECTED_COUNT_IN_DATABASE = ELBA_IMPORT_EXPECTED_COUNT_IMPORTED + ELBA_IMPORT_EXPECTED_COUNT_DUPLICATES;

	private final List<ImportExceptionEntity> testImportExceptions = Arrays.asList(
		new ImportExceptionEntity()
			.setValue("Übertrag"),
		new ImportExceptionEntity()
			.setValue("Online Sparen Auszahlung"),
		new ImportExceptionEntity()
			.setValue("Zahlungsreferenz: Übertrag"));

	private final List<TurnoverEntity> testTurnovers = Arrays.asList(
		new TurnoverEntity()
			.setDescription("Verwendungszweck: CAFE LINDENHOF LINZ 4020 Zahlungsreferenz: POS 4,60 AT K2 28.02. 08:24 Kartenzahlung mit Kartenfolge-Nr.: 2")
			.setDate(LocalDate.of(2025, Month.MARCH, 3))
			.setAmount(-4.6),
		new TurnoverEntity()
			.setDescription("ONLINE BANKING VOM 02.03 UM 17:26 Empfänger: Radwerkstatt Pichlinger OG Zahlungsreferenz: Rechnungsnummer: 2025-0187 IBAN Empfänger: AT422032000048216093 BIC Empfänger: ASPKAT2LXXX Empfänger: Hafnerstraße 131 4020 Linz an der Donau")
			.setDate(LocalDate.of(2025, Month.MARCH, 3))
			.setAmount(-148.9));

	@Autowired
	private TurnoverRepository turnoverRepository;

	@Autowired
	private ImportExceptionRepository importExceptionRepository;

	@Value("classpath:elba/meinelba_umsaetze_AT703418000007463519_2025-03.csv")
	private Resource testCsv;

	@BeforeEach
	public void init() {
		turnoverRepository.saveAll(testTurnovers);
		importExceptionRepository.saveAll(testImportExceptions);
	}

	@Test
	@DisplayName("Import CSV")
	public void testElbaImportApi() throws Exception {
		ElbaImportSummaryDto elbaImportSummary = performPostRequest(
			"/api/v1/import",
			testCsv,
			HttpStatus.OK,
			CustomMediaType.APPLICATION_CSV_VALUE,
			new TypeReference<>() {
			}
		);

		assertThat(elbaImportSummary).isNotNull();
		assertThat(elbaImportSummary.getCountExceptions()).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_EXCEPTIONS);
		assertThat(elbaImportSummary.getCountDuplicates()).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_DUPLICATES);
		assertThat(elbaImportSummary.getCountImported()).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_IMPORTED);

		assertThat(turnoverRepository.count()).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_IN_DATABASE);
	}
}