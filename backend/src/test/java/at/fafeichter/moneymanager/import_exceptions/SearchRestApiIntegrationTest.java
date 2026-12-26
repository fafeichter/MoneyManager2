package at.fafeichter.moneymanager.import_exceptions;

import at.fafeichter.moneymanager.model.pdto.error.ErrorDto;
import at.fafeichter.moneymanager.model.pdto.error.ErrorsDto;
import at.fafeichter.moneymanager.model.pdto.import_exception.ExistingImportExceptionDto;
import at.fafeichter.moneymanager.service.import_exceptions.SearchService;
import at.fafeichter.moneymanager.turnovers.base.AbstractBaseImportExceptionIntegrationTest;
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
@Sql(value = {"/sql/truncate-tables.sql", "/sql/insert-import-exceptions.sql"})
@DisplayName("Import-Exceptions Search REST API")
public class SearchRestApiIntegrationTest extends AbstractBaseImportExceptionIntegrationTest {

	@Autowired
	private SearchService searchService;

	@Test
	@DisplayName("Find Import-Exception by ID")
	public void testFindById() throws Exception {
		Integer id = searchService.findAll(null).getFirst().getId();

		ExistingImportExceptionDto importException = performGetRequest(
			String.format("/api/v1/importExceptions/%d", id),
			OK,
			new TypeReference<>() {
			}
		);

		isIdEqualTo(importException, id);
	}

	@Test
	@DisplayName("Find non-existing Import-Exception by ID")
	public void testFindByNonExistingById() throws Exception {
		Integer id = 999;

		ErrorsDto errors = performGetRequest(
			String.format("/api/v1/importExceptions/%d", id),
			NOT_FOUND,
			new TypeReference<>() {
			}
		);
		List<ErrorDto> fieldErrors = errors.getErrors();

		assertThat(errors.getSize()).isEqualTo(1);
		isListSizeEqualTo(fieldErrors, errors.getSize());

		ErrorDto firstError = fieldErrors.getFirst();
		assertThat(firstError.getField()).isEqualTo("id");
		assertThat(firstError.getMessage()).isEqualTo(String.format("import-exception #%d was not found", id));
	}

	@Test
	@DisplayName("Find all Import-Exceptions")
	public void testFindAll() throws Exception {
		List<ExistingImportExceptionDto> importExceptions = performGetRequest(
			"/api/v1/importExceptions",
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(importExceptions, 3);
		isInOrder(importExceptions, VALUE_ASC);
	}

	@Test
	@DisplayName("Find all Import-Exceptions order by Value DESC")
	public void testFindAllOrderByValueDesc() throws Exception {
		List<ExistingImportExceptionDto> importExceptions = performGetRequest(
			"/api/v1/importExceptions?order=value_desc",
			OK,
			new TypeReference<>() {
			}
		);

		isSizeEqualTo(importExceptions, 3);
		isInOrder(importExceptions, VALUE_DESC);
	}
}