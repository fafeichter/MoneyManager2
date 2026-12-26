package at.fafeichter.moneymanager.test.base;

import at.fafeichter.moneymanager.model.tenant.TenantContextAware;
import at.fafeichter.moneymanager.test.TestTenant;
import at.fafeichter.moneymanager.test.TestTenantContextHolder;
import at.fafeichter.moneymanager.test.TestTenantSwitcher;
import at.fafeichter.moneymanager.test.config.MockedResourceServerConfig;
import at.fafeichter.moneymanager.test.config.TestcontainersConfiguration;
import lombok.NonNull;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.convention.TestBean;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpMethod.*;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@ActiveProfiles("test")
@Sql("/sql/truncate-tables.sql")
@Import({
	MockedResourceServerConfig.class,
	TestcontainersConfiguration.class
})
public abstract class AbstractIntegrationTest extends AbstractUnitTest {

	@Autowired
	private MockMvc mvc;

	@TestBean
	private TenantContextAware tenantContext;

	@Autowired
	private TestTenantSwitcher tenantSwitcher;

	@Autowired
	private ObjectMapper objectMapper;

	static TenantContextAware tenantContext() {
		return new TestTenantContextHolder();
	}

	@BeforeEach
	public void beforeEachBase() {
		tenantSwitcher.reset();
	}

	/**
	 * Führt einen {@link HttpMethod#GET}-Request aus.
	 *
	 * @param requestUrl     URL
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @param responseType   Typ des Body im Response (optional)
	 * @param <T>            Typ des Body im Response
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected <T> T performGetRequest(@NonNull String requestUrl,
									  @NonNull HttpStatus responseStatus,
									  TypeReference<T> responseType) throws Exception {

		return performGetRequest(requestUrl, AuthenticationMethod.JWT, responseStatus, responseType);
	}

	/**
	 * Führt einen {@link HttpMethod#GET}-Request aus.
	 *
	 * @param requestUrl           URL
	 * @param responseStatus       erwarteter HTTP-Status des Responses
	 * @param responseType         Typ des Body im Response (optional)
	 * @param authenticationMethod Authentifizierungsmethode für den Request
	 * @param <T>                  Typ des Body im Response
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected <T> T performGetRequest(@NonNull String requestUrl,
									  @NonNull AuthenticationMethod authenticationMethod,
									  @NonNull HttpStatus responseStatus,
									  TypeReference<T> responseType) throws Exception {

		return doHttpRequest(GET, requestUrl, authenticationMethod, responseStatus, responseType);
	}

	/**
	 * Führt einen {@link HttpMethod#POST}-Request aus.
	 *
	 * @param <T>            Typ des Body im Response
	 * @param requestUrl     URL
	 * @param content        Body
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @param responseType   Typ des Body im Response (optional)
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected <T> T performPostRequest(@NonNull String requestUrl,
									   Object content, @NonNull HttpStatus responseStatus,
									   TypeReference<T> responseType) throws Exception {

		return performPostRequest(requestUrl, content, responseStatus, MediaType.APPLICATION_JSON_VALUE, responseType);
	}

	/**
	 * Führt einen {@link HttpMethod#POST}-Request aus.
	 *
	 * @param <T>            Typ des Body im Response
	 * @param requestUrl     URL
	 * @param content        Body
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @param contentType    Content-Type des Body im Response
	 * @param responseType   Typ des Body im Response (optional)
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected <T> T performPostRequest(@NonNull String requestUrl,
									   Object content, @NonNull HttpStatus responseStatus,
									   String contentType,
									   TypeReference<T> responseType) throws Exception {

		return doHttpRequest(POST, requestUrl, AuthenticationMethod.JWT, content, contentType, responseStatus
			, responseType);
	}

	/**
	 * Führt einen {@link HttpMethod#DELETE}-Request aus.
	 *
	 * @param requestUrl     URL
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected void performDeleteRequest(@NonNull String requestUrl,
										@NonNull HttpStatus responseStatus) throws Exception {

		doHttpRequest(DELETE, requestUrl, responseStatus);
	}

	/**
	 * Führt einen {@link HttpMethod#DELETE}-Request aus.
	 *
	 * @param <T>            Typ des Body im Response
	 * @param requestUrl     URL
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected <T> T performDeleteRequest(@NonNull String requestUrl,
										 @NonNull HttpStatus responseStatus,
										 TypeReference<T> responseType) throws Exception {

		return doHttpRequest(DELETE, requestUrl, AuthenticationMethod.JWT, responseStatus, responseType);
	}

	/**
	 * Führt einen {@link HttpMethod#PUT}-Request aus.
	 *
	 * @param <T>            Typ des Body im Response
	 * @param requestUrl     URL
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @param responseType   Typ des Body im Response (optional)
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	protected <T> T performPutRequest(@NonNull String requestUrl,
									  Object content,
									  @NonNull HttpStatus responseStatus,
									  TypeReference<T> responseType) throws Exception {

		return doHttpRequest(PUT, requestUrl, AuthenticationMethod.JWT, content, APPLICATION_JSON_VALUE,
			responseStatus, responseType);
	}

	/**
	 * Führt einen Request aus.
	 *
	 * @param requestUrl     URL
	 * @param responseStatus erwarteter HTTP-Status des Responses
	 * @param <T>            Typ des Body im Response
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue,UnusedReturnValue")
	private <T> T doHttpRequest(@NonNull HttpMethod requestMethod,
								@NonNull String requestUrl,
								@NonNull HttpStatus responseStatus) throws Exception {

		return doHttpRequest(requestMethod, requestUrl, AuthenticationMethod.JWT, responseStatus, null);
	}

	/**
	 * Führt einen Request aus.
	 *
	 * @param requestMethod        HTTP-Methode des Requests
	 * @param requestUrl           URL
	 * @param responseStatus       erwarteter HTTP-Status des Responses
	 * @param authenticationMethod Authentifizierungsmethode für den Request
	 * @param <T>                  Typ des Body im Response
	 * @param responseType         Typ des Body im Response (optional)
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	@SuppressWarnings("SameParameterValue")
	private <T> T doHttpRequest(@NonNull HttpMethod requestMethod,
								@NonNull String requestUrl,
								@NonNull AuthenticationMethod authenticationMethod,
								@NonNull HttpStatus responseStatus,
								TypeReference<T> responseType) throws Exception {

		T response = null;

		MvcResult mvcResult = executeHttpRequest(requestMethod, requestUrl, authenticationMethod, null,
			APPLICATION_JSON_VALUE,
			responseStatus);
		String responseAsString = mvcResult.getResponse().getContentAsString();

		if (responseType != null && !responseType.getType().equals(Void.class)) {
			assertThat(responseAsString).isNotEmpty();

			response = objectMapper.readValue(responseAsString, responseType);
			assertThat(response).isNotNull();
		} else {
			assertThat(responseAsString).isEmpty();
		}

		return response;
	}

	/**
	 * Führt einen Request aus.
	 *
	 * @param <T>                  Typ des Body im Response
	 * @param requestUrl           URL
	 * @param authenticationMethod Authentifizierungsmethode für den Request
	 * @param body                 Body des Requests
	 * @param contentType          Content-Type des Body im Request
	 * @param responseStatus       erwarteter HTTP-Status des Responses
	 * @param responseType         Typ des Body im Response (optional)
	 * @return Body als generisches Objekt, falls <code>responseType</code> leer, dann null
	 * @throws Exception im Fehlerfall
	 */
	private <T> T doHttpRequest(@NonNull HttpMethod requestMethod,
								@NonNull String requestUrl,
								@NonNull AuthenticationMethod authenticationMethod,
								Object body,
								String contentType,
								@NonNull HttpStatus responseStatus,
								TypeReference<T> responseType) throws Exception {

		T response = null;

		MvcResult mvcResult = executeHttpRequest(requestMethod, requestUrl, authenticationMethod, body,
			contentType, responseStatus);

		if (responseType != null) {
			String responseAsString = mvcResult.getResponse().getContentAsString();
			assertThat(responseAsString).isNotEmpty();

			response = objectMapper.readValue(responseAsString, responseType);
			assertThat(response).isNotNull();

		}

		return response;
	}

	/**
	 * Führt einen Request aus.
	 *
	 * @param requestUrl           URL
	 * @param authenticationMethod Authentifizierungsmethode für den Request
	 * @param contentType          Content-Type des Body im Request
	 * @param responseStatus       erwarteter HTTP-Status des Responses
	 * @return Ergebnis des Requests
	 * @throws Exception im Fehlerfall
	 */
	private MvcResult executeHttpRequest(@NonNull HttpMethod requestMethod,
										 @NonNull String requestUrl,
										 @NonNull AuthenticationMethod authenticationMethod,
										 Object body,
										 String contentType,
										 @NonNull HttpStatus responseStatus) throws Exception {

		MockHttpServletRequestBuilder request;

		if (requestMethod.equals(GET)) {
			request = get(requestUrl);
		} else if (requestMethod.equals(POST)) {
			request = post(requestUrl);
		} else if (requestMethod.equals(PUT)) {
			request = put(requestUrl);
		} else if (requestMethod.equals(DELETE)) {
			request = delete(requestUrl);
		} else {
			throw new IllegalStateException((String.format("Ungültiger Wert: %s", requestMethod)));
		}

		if (body != null && contentType != null) {
			request.contentType(contentType);

			if (body instanceof Resource resource) {
				request.content(resource.getContentAsByteArray());
			} else if (contentType.equals(MediaType.APPLICATION_JSON_VALUE)) {
				request.content(objectMapper.writeValueAsBytes(body));
			} else {
				request.content(body.toString());
			}
		}

		HttpHeaders httpHeaders = new HttpHeaders();

		if (authenticationMethod == AuthenticationMethod.JWT) {
			httpHeaders.setBearerAuth(tenantSwitcher.getCurrentJwt());
		}

		ResultActions resultActions = mvc
			.perform(request.headers(httpHeaders))
			.andExpect(status().is(responseStatus.value()));

		if (body != null) {
			resultActions.andExpect(content().contentType(APPLICATION_JSON));
		}

		return resultActions.andReturn();
	}

	protected void switchTenant(TestTenant tenant) {
		tenantSwitcher.switchTenant(tenant);
	}
}