package at.fafeichter.moneymanager.description_fields;

import at.fafeichter.moneymanager.model.pdto.description_field.ExistingDescriptionFieldDto;
import at.fafeichter.moneymanager.model.pdto.error.ErrorDto;
import at.fafeichter.moneymanager.model.pdto.error.ErrorsDto;
import at.fafeichter.moneymanager.service.description_fields.SearchService;
import at.fafeichter.moneymanager.turnovers.base.AbstractBaseDescriptionFieldsIntegrationTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.jdbc.Sql;
import tools.jackson.core.type.TypeReference;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.springframework.http.HttpStatus.NOT_FOUND;
import static org.springframework.http.HttpStatus.OK;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@SpringBootTest
@AutoConfigureMockMvc
@Sql({"/sql/truncate-tables.sql", "/sql/insert-description-fields.sql"})
@DisplayName("Description-Fields Search REST API")
public class SearchRestApiIntegrationTest extends AbstractBaseDescriptionFieldsIntegrationTest {

	@Autowired
	private SearchService searchService;

	@Test
	@DisplayName("Find Description-Field by ID")
	public void testFindById() throws Exception {
		Integer id = searchService.findAll(null).getFirst().getId();

		ExistingDescriptionFieldDto descriptionField = performGetRequest(
			String.format("/api/v1/descriptionFields/%d", id),
			OK,
			new TypeReference<>() {
			}
		);

		isIdEqualTo(descriptionField, id);
	}

	@Test
	@DisplayName("Find non-existing Description-Field by ID")
	public void testFindByNonExistingById() throws Exception {
		Integer id = 999;

		ErrorsDto errors = performGetRequest(
			String.format("/api/v1/descriptionFields/%d", id),
			NOT_FOUND,
			new TypeReference<>() {
			}
		);
		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(1);
		isListSizeEqualTo(fieldErrors, errors.getSize());

		ErrorDto firstError = fieldErrors.getFirst();
		assertThat(firstError.getField()).isEqualTo("id");
		assertThat(firstError.getMessage()).isEqualTo(String.format("description-field #%d was not found", id));
	}

	@Test
	@DisplayName("Find all Description-Fields")
	public void testFindAll() throws Exception {
		List<ExistingDescriptionFieldDto> descriptionFields = performGetRequest(
			"/api/v1/descriptionFields",
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(descriptionFields, 9);
		isInOrder(descriptionFields, VALUE_ASC);
	}

	@Test
	@DisplayName("Find all Description-Fields order by Value DESC")
	public void testFindAllOrderByValueDesc() throws Exception {
		List<ExistingDescriptionFieldDto> descriptionFields = performGetRequest(
			"/api/v1/descriptionFields?order=value_desc",
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(descriptionFields, 9);
		isInOrder(descriptionFields, VALUE_DESC);
	}
}