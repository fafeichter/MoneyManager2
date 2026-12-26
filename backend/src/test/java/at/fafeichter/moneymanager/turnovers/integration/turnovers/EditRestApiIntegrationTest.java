package at.fafeichter.moneymanager.turnovers.integration.turnovers;

import at.fafeichter.moneymanager.model.jpa.TurnoverEntity;
import at.fafeichter.moneymanager.model.pdto.error.ErrorDto;
import at.fafeichter.moneymanager.model.pdto.error.ErrorsDto;
import at.fafeichter.moneymanager.model.pdto.turnover.ExistingTurnoverDto;
import at.fafeichter.moneymanager.service.turnovers.SearchService;
import at.fafeichter.moneymanager.turnovers.base.AbstractBaseTurnoversIntegrationTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import tools.jackson.core.type.TypeReference;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

import static at.fafeichter.moneymanager.util.CollectionConversationUtils.extractField;
import static java.time.Month.JANUARY;
import static org.apache.commons.lang3.StringUtils.normalizeSpace;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.*;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@Sql({"/sql/truncate-tables.sql", "/sql/insert-turnovers.sql"})
@DisplayName("Turnovers Edit REST-API")
public class EditRestApiIntegrationTest extends AbstractBaseTurnoversIntegrationTest {

	private static final Random RANDOM_GENERATOR = new Random();

	@Autowired
	private SearchService searchService;

	private TurnoverEntity randomTurnover;

	@BeforeEach
	public void beforeEach() {
		List<TurnoverEntity> all = searchService.findAll(null, null);

		randomTurnover = all.get(RANDOM_GENERATOR.nextInt(all.size()));
	}

	@Test
	@DisplayName("Insert new Turnover")
	public void testInsert() throws Exception {
		TurnoverEntity toInsert = new TurnoverEntity()
			.setDescription("sushi")
			.setDate(LocalDate.of(TWO_K_99, JANUARY, 1))
			.setAmount(-111.11);

		ExistingTurnoverDto inserted = performPostRequest(
			"/api/v1/turnovers",
			toInsert,
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(inserted).isNotNull();
		assertThat(inserted.getId()).isNotNull();
		assertThat(inserted.getDescription()).isEqualTo(toInsert.getDescription());
		assertThat(inserted.getDescription()).isEqualTo(normalizeSpace(toInsert.getDescription()));
		assertThat(inserted.getDate()).isEqualTo(toInsert.getDate());
		assertThat(inserted.getAmount()).isEqualTo(toInsert.getAmount());
	}

	@Test
	@DisplayName("Insert new Turnover with multiple Whitespaces in Description")
	public void testInsertWithMultipleWhitespacesInDescription() throws Exception {
		TurnoverEntity toInsert = new TurnoverEntity()
			.setDescription("  lorem    ipsum     ")
			.setDate(LocalDate.of(TWO_K_99, JANUARY, 1))
			.setAmount(-111.11);

		ExistingTurnoverDto inserted = performPostRequest(
			"/api/v1/turnovers",
			toInsert,
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(inserted).isNotNull();
		assertThat(inserted.getId()).isNotNull();
		assertThat(inserted.getDescription()).isEqualTo("lorem ipsum");
		assertThat(inserted.getDate()).isEqualTo(toInsert.getDate());
		assertThat(inserted.getAmount()).isEqualTo(toInsert.getAmount());
	}

	@Test
	@DisplayName("Insert new Turnover with empty Fields")
	public void testInsertWithEmptyFields() throws Exception {
		ErrorsDto errors = performPostRequest(
			"/api/v1/turnovers",
			new TurnoverEntity(),
			BAD_REQUEST,
			new TypeReference<>() {
			}
		);
		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(3);
		assertThat(fieldErrors).hasSize(errors.getSize());

		List<String> fields = extractField(fieldErrors, ErrorDto::getField);
		List<String> messages = extractField(fieldErrors, ErrorDto::getMessage);

		assertThat(fields).containsExactlyInAnyOrder("description", "amount", "date");
		assertThat(messages).containsExactlyInAnyOrder(
			"must not be null",
			"must not be null",
			"must not be blank"
		);
	}

	@Test
	@DisplayName("Edit Description of existing Turnover")
	public void testEditDescription() throws Exception {
		randomTurnover.setDescription("lorem ipsum");

		ExistingTurnoverDto modified = performPutRequest(
			"/api/v1/turnovers",
			randomTurnover,
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(modified.getDescription()).isEqualTo(randomTurnover.getDescription());
		assertThat(modified.getDescription()).isEqualTo(normalizeSpace(modified.getDescription()));
	}

	@Test
	@DisplayName("Edit Description of existing Turnover to Description with multiple Whitespaces in Description")
	public void testEditDescriptionWithMultipleWhitespaces() throws Exception {
		randomTurnover.setDescription("      lorem       ipsum        ");

		ExistingTurnoverDto modified = performPutRequest(
			"/api/v1/turnovers",
			randomTurnover,
			OK,
			new TypeReference<>() {
			}
		);

		assertThat(modified).isNotNull();
		assertThat(modified.getDescription()).isEqualTo("lorem ipsum");
	}

	@Test
	@DisplayName("Edit non-existing Turnover")
	public void testEditNonExisting() throws Exception {
		int nonExistingId = 101010;

		ErrorsDto errors = performPutRequest(
			"/api/v1/turnovers",
			randomTurnover.setId(nonExistingId),
			NOT_FOUND,
			new TypeReference<>() {
			}
		);
		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(1);
		isListSizeEqualTo(fieldErrors, errors.getSize());

		ErrorDto firstError = fieldErrors.getFirst();
		assertThat(firstError.getField()).isEqualTo("id");
		assertThat(firstError.getMessage()).isEqualTo(String.format("turnover #%d was not found", nonExistingId));
	}

	@Test
	@DisplayName("Edit existing Turnover with empty Fields")
	public void testEditWithEmptyFields() throws Exception {
		ErrorsDto errors = performPutRequest(
			"/api/v1/turnovers",
			new TurnoverEntity().setId(randomTurnover.getId()),
			BAD_REQUEST,
			new TypeReference<>() {
			}
		);
		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(3);
		isListSizeEqualTo(fieldErrors, errors.getSize());

		List<String> fields = extractField(fieldErrors, ErrorDto::getField);
		List<String> messages = extractField(fieldErrors, ErrorDto::getMessage);

		assertThat(fields).containsExactlyInAnyOrder("description", "amount", "date");
		assertThat(messages).containsExactlyInAnyOrder(
			"must not be null",
			"must not be null",
			"must not be blank"
		);
	}

	@Test
	@DisplayName("Edit existing Turnover with invalid Amount")
	public void testEditWithInvalidAmount() throws Exception {
		ErrorsDto errors = performPutRequest(
			"/api/v1/turnovers",
			randomTurnover.setAmount(0.0),
			BAD_REQUEST,
			new TypeReference<>() {
			}
		);
		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(1);
		isListSizeEqualTo(fieldErrors, errors.getSize());

		ErrorDto firstError = fieldErrors.getFirst();
		assertThat(firstError.getField()).isEqualTo("amount");
		assertThat(firstError.getMessage()).isEqualTo("must not be zero");
	}

	@Test
	@DisplayName("Delete Turnover by ID")
	public void testDelete() throws Exception {
		Integer id = randomTurnover.getId();

		performDeleteRequest(
			String.format("/api/v1/turnovers/%d", id),
			OK
		);

		assertThat(searchService.findById(id)).isNull();
	}

	@Test
	@DisplayName("Delete non-existing Turnover by ID")
	public void testDeleteNonExisting() throws Exception {
		ErrorsDto errors = performDeleteRequest(
			String.format("/api/v1/turnovers/%d", 9999),
			NOT_FOUND,
			new TypeReference<>() {
			}
		);

		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(1);
		assertThat(fieldErrors).hasSize(errors.getSize());

		List<String> fields = extractField(fieldErrors, ErrorDto::getField);
		List<String> messages = extractField(fieldErrors, ErrorDto::getMessage);

		assertThat(fields).containsExactlyInAnyOrder("id");
		assertThat(messages).containsExactlyInAnyOrder(
			"turnover #9999 was not found"
		);
	}
}