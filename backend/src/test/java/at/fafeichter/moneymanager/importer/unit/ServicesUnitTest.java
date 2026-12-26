package at.fafeichter.moneymanager.importer.unit;

import at.fafeichter.moneymanager.importer.base.AbstractUnitTest;
import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoverDto;
import at.fafeichter.moneymanager.model.pdto.importer.ElbaTurnoversDto;
import at.fafeichter.moneymanager.repository.ImportExceptionRepository;
import at.fafeichter.moneymanager.repository.TurnoverRepository;
import at.fafeichter.moneymanager.service.importer.ElbaCsvConversationService;
import at.fafeichter.moneymanager.service.importer.ElbaImportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.time.Month;
import java.util.ArrayList;

import static java.time.LocalDate.of;
import static java.time.LocalDateTime.of;
import static java.util.Collections.nCopies;
import static java.util.Currency.getInstance;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.anyIterable;
import static org.mockito.Mockito.when;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
@DisplayName("Services")
public class ServicesUnitTest extends AbstractUnitTest {

	private final Resource testCsv = new ClassPathResource("elba/meinelba_umsaetze_AT703418000007463519_2025-03.csv");

	@Mock
	private TurnoverRepository turnoverRepository;

	@Mock
	private ImportExceptionRepository importExceptionRepository;

	@Mock
	private ModelMapper modelMapper;

	@InjectMocks
	private ElbaImportService elbaImportService;

	private ElbaTurnoversDto elbaTurnoversDto;

	@InjectMocks
	private ElbaCsvConversationService elbaCsvConversationService;

	@BeforeEach
	public void init() throws IOException {
		elbaCsvConversationService = new ElbaCsvConversationService();

		ArrayList<TurnoverEntity> mockedResult = new ArrayList<>(nCopies(ELBA_IMPORT_EXPECTED_COUNT_IMPORTED, new TurnoverEntity()));

		when(importExceptionRepository.findAll()).thenReturn(testImportExceptions);
		when(turnoverRepository.findAll()).thenReturn(testTurnovers);
		when(turnoverRepository.saveAll(anyIterable())).thenReturn(mockedResult);

		elbaTurnoversDto = elbaCsvConversationService.parseCsv(testCsv.getInputStream());

		assertThat(elbaTurnoversDto).isNotEmpty().hasSize(ELBA_IMPORT_EXPECTED_COUNT_PARSED);
	}

	@Test
	@DisplayName("CSV Conversation")
	public void testCsvConversation() {
		ElbaTurnoverDto elbaTurnoverDto = elbaTurnoversDto.get(16);

		assertThat(elbaTurnoverDto).isNotNull();
		assertThat(elbaTurnoverDto.getDescription()).isEqualTo("Verwendungszweck: OEBB TICKET LINZ HBF 4020 Zahlungsreferenz: POS          17,40 AT  K2   11.03. 06:52 Kartenzahlung mit Kartenfolge-Nr.: 2");
		assertThat(elbaTurnoverDto.getAmount()).isEqualTo(-17.4);
		assertThat(elbaTurnoverDto.getCurrency()).isEqualTo(getInstance("EUR"));
		assertThat(elbaTurnoverDto.getDate()).isEqualTo(of(2025, Month.MARCH, 12));
		assertThat(elbaTurnoverDto.getValuta()).isEqualTo(of(2025, Month.MARCH, 11));
		assertThat(elbaTurnoverDto.getPrintDate()).isEqualTo(of(2025, Month.MARCH, 12, 10, 22, 14, 380 * 1000000));
	}

	@Test
	@DisplayName("Keep Whitespaces in Description on CSV Conversation")
	public void testKeepWhitespacesInDescription() {
		ElbaTurnoverDto elbaTurnoverDto1 = elbaTurnoversDto.getFirst();
		assertThat(elbaTurnoverDto1).isNotNull();
		assertThat(elbaTurnoverDto1.getDescription()).isEqualTo("Auftraggeber: Lukas Brandner Zahlungsreferenz: Übertrag IBAN Auftraggeber: AT233418000031857246 BIC Auftraggeber: RZOOAT2L180 Auftraggeber: Lindengasse 14/8, 4020 Linz");

		ElbaTurnoverDto elbaTurnoverDto2 = elbaTurnoversDto.get(1);
		assertThat(elbaTurnoverDto2).isNotNull();
		assertThat(elbaTurnoverDto2.getDescription()).isEqualTo("Verwendungszweck: CAFE LINDENHOF LINZ 4020 Zahlungsreferenz: POS           4,60 AT  K2   28.02. 08:24 Kartenzahlung mit Kartenfolge-Nr.: 2");
	}

	@Test
	@DisplayName("Correct Count of Exceptions / Duplicates / Imported")
	public void testCsvProcessing() {
		elbaImportService.transformDescriptions(elbaTurnoversDto);

		Integer countExceptions = elbaImportService.removeExceptions(elbaTurnoversDto);
		Integer countDuplicates = elbaImportService.removeDuplicates(elbaTurnoversDto);
		Integer countImported = elbaImportService.save(elbaTurnoversDto);

		assertThat(countExceptions).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_EXCEPTIONS);
		assertThat(countDuplicates).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_DUPLICATES);
		assertThat(countImported).isEqualTo(ELBA_IMPORT_EXPECTED_COUNT_IMPORTED);
	}

	@Test
	@DisplayName("Description Transformation")
	public void testDescriptionTransformation() {
		elbaImportService.transformDescriptions(elbaTurnoversDto);

		assertThat(elbaTurnoversDto.get(0).getDescription()).isEqualTo("Auftraggeber: Lukas Brandner Zahlungsreferenz: Übertrag IBAN Auftraggeber: AT233418000031857246 BIC Auftraggeber: RZOOAT2L180 Auftraggeber: Lindengasse 14/8, 4020 Linz");
		assertThat(elbaTurnoversDto.get(1).getDescription()).isEqualTo("Verwendungszweck: CAFE LINDENHOF LINZ 4020 Zahlungsreferenz: POS 4,60 AT K2 28.02. 08:24 Kartenzahlung mit Kartenfolge-Nr.: 2");
		assertThat(elbaTurnoversDto.get(2).getDescription()).isEqualTo("ONLINE BANKING VOM 02.03 UM 17:26 Empfänger: Radwerkstatt Pichlinger OG Zahlungsreferenz: Rechnungsnummer: 2025-0187 IBAN Empfänger: AT422032000048216093 BIC Empfänger: ASPKAT2LXXX Empfänger: Hafnerstraße 131 4020 Linz an der Donau");
	}
}