package com.spire.platform.u20221e121.shared.interfaces.rest.handlers;

import com.spire.platform.u20221e121.missions.domain.exceptions.DuplicateMissionAssignmentException;
import com.spire.platform.u20221e121.missions.domain.exceptions.UnknownOrbitClassException;
import com.spire.platform.u20221e121.shared.interfaces.rest.resources.ErrorResource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * Translates domain and request failures into documented HTTP responses.
 * @author u20221e121
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** Creates the GlobalExceptionHandler base component. */
    public GlobalExceptionHandler() {
    }

    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * Preserves standard HTTP statuses for unsupported routes, methods, and media types.
     * @param exception framework request error
     * @param request current HTTP request
     * @return structured error with the appropriate HTTP status
     */
    @ExceptionHandler({HttpRequestMethodNotSupportedException.class, HttpMediaTypeNotSupportedException.class,
            HttpMediaTypeNotAcceptableException.class, NoResourceFoundException.class})
    public ResponseEntity<ErrorResource> invalidOperation(Exception exception, HttpServletRequest request) {
        if (exception instanceof HttpRequestMethodNotSupportedException) {
            return error(HttpStatus.METHOD_NOT_ALLOWED, "HTTP method is not supported for this resource.", request);
        }
        if (exception instanceof HttpMediaTypeNotSupportedException) {
            return error(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Content type is not supported. Use application/json.", request);
        }
        if (exception instanceof HttpMediaTypeNotAcceptableException) {
            return error(HttpStatus.NOT_ACCEPTABLE, "Requested response media type is not supported.", request);
        }
        return error(HttpStatus.NOT_FOUND, "Resource was not found.", request);
    }

    /**
     * Reports invalid domain input.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler({IllegalArgumentException.class, UnknownOrbitClassException.class})
    public ResponseEntity<ErrorResource> invalidInput(RuntimeException exception, HttpServletRequest request) {
        return error(HttpStatus.BAD_REQUEST, exception.getMessage(), request);
    }

    /**
     * Reports request validation errors.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResource> validation(MethodArgumentNotValidException exception, HttpServletRequest request) {
        String message = exception.getBindingResult().getFieldErrors().stream()
                .map(field -> field.getField() + ": " + field.getDefaultMessage()).sorted().collect(Collectors.joining("; "));
        return error(HttpStatus.BAD_REQUEST, message, request);
    }

    /**
     * Reports invalid JSON and field types.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResource> malformedJson(HttpMessageNotReadableException exception, HttpServletRequest request) {
        return error(HttpStatus.BAD_REQUEST, "Malformed JSON or invalid field type or enum value.", request);
    }

    /**
     * Reports data validation constraints.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResource> constraintViolation(ConstraintViolationException exception, HttpServletRequest request) {
        return error(HttpStatus.BAD_REQUEST, "Request violates data validation constraints.", request);
    }

    /**
     * Reports a duplicate satellite and day.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler(DuplicateMissionAssignmentException.class)
    public ResponseEntity<ErrorResource> duplicate(DuplicateMissionAssignmentException exception, HttpServletRequest request) {
        return error(HttpStatus.CONFLICT, exception.getMessage(), request);
    }

    /**
     * Handles database constraints and concurrent duplicate requests.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResource> concurrentConflict(DataIntegrityViolationException exception, HttpServletRequest request) {
        if (exception.getMostSpecificCause().getMessage() != null
                && exception.getMostSpecificCause().getMessage().contains("uk_mission_satellite_requested_day")) {
            return error(HttpStatus.CONFLICT, "A mission assignment already exists for this satellite on the requested day.", request);
        }
        LOGGER.error("Unexpected persistence constraint failure", exception);
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected persistence error occurred.", request);
    }

    /**
     * Logs unexpected failures and returns a generic error.
     * @param exception failure being handled
     * @param request current HTTP request
     * @return structured HTTP error response
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResource> unexpected(Exception exception, HttpServletRequest request) {
        LOGGER.error("Unexpected request failure", exception);
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred.", request);
    }

    private ResponseEntity<ErrorResource> error(HttpStatus status, String message, HttpServletRequest request) {
        return ResponseEntity.status(status).body(new ErrorResource(LocalDateTime.now(), status.value(),
                status.getReasonPhrase(), message, request.getRequestURI()));
    }
}
