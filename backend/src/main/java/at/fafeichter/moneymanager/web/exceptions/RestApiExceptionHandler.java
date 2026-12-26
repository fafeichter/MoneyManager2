package at.fafeichter.moneymanager.web.exceptions;

import at.fafeichter.moneymanager.model.pdto.error.ErrorDto;
import at.fafeichter.moneymanager.model.pdto.error.ErrorsDto;
import at.fafeichter.moneymanager.validation.DescriptionFieldId;
import at.fafeichter.moneymanager.validation.ImportExceptionId;
import at.fafeichter.moneymanager.validation.TurnoverId;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import jakarta.validation.Valid;
import lombok.NonNull;
import org.springframework.core.NestedRuntimeException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.*;

/**
 * @author Fabian Feichter
 * @since 26.12.2026
 */
@ControllerAdvice
@RestController
public class RestApiExceptionHandler extends ResponseEntityExceptionHandler {

	private static final String FIELD_ERROR_PLACEHOLDER = "*";
	private static final String PROPERTY_PATH_SEPARATOR = ".";

	/**
	 * Handelt {@link ConstraintViolationException}'s.
	 *
	 * @param exception Exception
	 * @param request   Request
	 * @return {@link ResponseEntity}
	 */
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> handleConstraintViolation(
		ConstraintViolationException exception,
		WebRequest request) {

		ErrorsDto errors = new ErrorsDto();
		HttpStatus status;

		Optional<ConstraintViolation<?>> notFoundViolations = exception.getConstraintViolations()
			.stream()
			.filter(constraintViolation ->
				constraintViolation.getConstraintDescriptor().getAnnotation() instanceof TurnoverId
					|| constraintViolation.getConstraintDescriptor().getAnnotation() instanceof DescriptionFieldId
					|| constraintViolation.getConstraintDescriptor().getAnnotation() instanceof ImportExceptionId)
			.findFirst();

		if (notFoundViolations.isPresent()) {
			status = NOT_FOUND;

			errors.addErrors(new ErrorDto()
				.setField(getFieldFromPath(notFoundViolations.get().getPropertyPath()))
				.setMessage(notFoundViolations.get().getMessage()));
		} else {
			status = BAD_REQUEST;

			errors.setErrors(exception.getConstraintViolations()
				.stream()
				.map(violation -> new ErrorDto(getFieldFromPath(violation.getPropertyPath()), violation.getMessage()))
				.collect(Collectors.toList()));
		}

		return handleExceptionInternal(exception, errors, new HttpHeaders(), status, request);
	}

	/**
	 * Handelt {@link DataIntegrityViolationException}'s.
	 *
	 * @param exception Exception
	 * @param request   Request
	 * @return {@link ResponseEntity}
	 */
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<Object> handleDataIntegrityViolation(DataIntegrityViolationException exception,
															   WebRequest request) {

		ErrorsDto errors = new ErrorsDto().addErrors(new ErrorDto()
			.setField(FIELD_ERROR_PLACEHOLDER)
			.setMessage(getThrowableMessage(exception)));

		return handleExceptionInternal(exception, errors, new HttpHeaders(), BAD_REQUEST, request);
	}

	/**
	 * Handelt {@link RuntimeException}'s.
	 *
	 * @param exception Exception
	 * @param request   Request
	 * @return {@link ResponseEntity}
	 */
	@ExceptionHandler({
		NullPointerException.class,
		IllegalArgumentException.class,
		IllegalStateException.class
	})
	public ResponseEntity<Object> handleInternalError(RuntimeException exception,
													  WebRequest request) {

		ErrorsDto errors = new ErrorsDto().addErrors(new ErrorDto()
			.setField(FIELD_ERROR_PLACEHOLDER)
			.setMessage(exception.getCause().getLocalizedMessage()));

		return handleExceptionInternal(exception, errors, new HttpHeaders(), INTERNAL_SERVER_ERROR, request);
	}

	/**
	 * Handelt {@link HttpMessageNotReadableException}'s.
	 *
	 * @param exception Exception
	 * @param headers   Header
	 * @param status    HTTP-Status
	 * @param request   Request
	 * @return {@link ResponseEntity}
	 */
	@Override
	public ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException exception,
															   HttpHeaders headers,
															   HttpStatusCode status,
															   WebRequest request) {

		ErrorsDto errors = new ErrorsDto().addErrors(new ErrorDto()
			.setField(FIELD_ERROR_PLACEHOLDER)
			.setMessage(getThrowableMessage(exception)));

		return handleExceptionInternal(exception, errors, new HttpHeaders(), BAD_REQUEST, request);
	}

	/**
	 * Handelt {@link MethodArgumentNotValidException}'s.
	 *
	 * @param exception Exception
	 * @param headers   Header
	 * @param status    HTTP-Status
	 * @param request   Request
	 * @return {@link ResponseEntity}
	 * @see Valid
	 */
	@Override
	public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException exception,
															   HttpHeaders headers,
															   HttpStatusCode status,
															   WebRequest request) {

		ErrorsDto errors = new ErrorsDto();

		List<FieldError> idFieldErrors = exception.getBindingResult().getFieldErrors()
			.stream()
			.filter(fieldError -> fieldError.getField().equals("id"))
			.collect(Collectors.toList());

		if (!CollectionUtils.isEmpty(idFieldErrors)) {
			status = NOT_FOUND;

			errors.setErrors(idFieldErrors
				.stream()
				.map(fieldError -> new ErrorDto(fieldError.getField(), fieldError.getDefaultMessage()))
				.collect(Collectors.toList()));
		} else {
			errors.setErrors(exception.getBindingResult()
				.getFieldErrors()
				.stream()
				.map(fieldError -> new ErrorDto(fieldError.getField(), fieldError.getDefaultMessage()))
				.collect(Collectors.toList()));
		}

		return handleExceptionInternal(exception, errors, headers, status, request);
	}

	/**
	 * Liefert die Beschreibung einer {@link NestedRuntimeException};
	 *
	 * @param exception Exception
	 * @return Beschreibung
	 */
	private String getThrowableMessage(@NonNull NestedRuntimeException exception) {
		Throwable rootCause = exception.getRootCause();

		return rootCause != null ? rootCause.getLocalizedMessage() : exception.getCause().getLocalizedMessage();
	}

	/**
	 * Liefert den Namen der Property aus einem {@link Path}.
	 *
	 * @param path Pfad
	 * @return Name der Property
	 */
	private String getFieldFromPath(@NonNull Path path) {
		String property;

		String pathAsString = path.toString();
		int indexOfLastSeparator = pathAsString.lastIndexOf(PROPERTY_PATH_SEPARATOR);

		if (indexOfLastSeparator != -1) {
			property = pathAsString.substring(indexOfLastSeparator + 1);
		} else {
			property = pathAsString;
		}

		return property;
	}
}