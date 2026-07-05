package com.spring.ai.using.search.common.exception;

import com.spring.ai.using.search.ai.domain.exception.AiException;
import com.spring.ai.using.search.common.constant.ExceptionMessage;
import com.spring.ai.using.search.common.model.ErrorResponse;
import com.spring.ai.using.search.common.model.ValidationErrorModel;
import com.spring.ai.using.search.common.util.CustomResponseBuilder;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Global exception handler that converts application exceptions into consistent error responses.
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class CustomExceptionHandler extends ResponseEntityExceptionHandler {

  private final Environment environment;
  private final CustomResponseBuilder responseBuilder;

  @ExceptionHandler(CustomException.class)
  public <T> ResponseEntity<ErrorResponse<T>> customExceptionHandler(
      CustomException customException) {

    return responseBuilder.buildErrorResponse(
        customException.getMessage(),
        customException.getDetail(),
        customException.getHttpStatus(),
        null);
  }

  @ExceptionHandler(NullPointerException.class)
  public <T> ResponseEntity<ErrorResponse<T>> nullPointerExceptionHandler(
      NullPointerException nullPointerException) {

    return responseBuilder.buildErrorResponse(
        environment.getProperty(ExceptionMessage.INTERNAL_SERVER_ERROR),
        null,
        HttpStatus.INTERNAL_SERVER_ERROR,
        null);
  }

  @ExceptionHandler(AiException.class)
  public <T> ResponseEntity<ErrorResponse<T>> aiExceptionHandler(AiException aiException) {

    return responseBuilder.buildErrorResponse(
        aiException.getMessage(), aiException.getCode(), aiException.getHttpStatus(), null);
  }

  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(
      @NonNull MethodArgumentNotValidException ex,
      @NonNull HttpHeaders headers,
      @NonNull HttpStatusCode status,
      @NonNull WebRequest request) {

    List<ValidationErrorModel> validationErrors =
        ex.getBindingResult().getFieldErrors().stream()
            .map(
                fieldErr -> {
                  ValidationErrorModel errorModel = new ValidationErrorModel();
                  errorModel.setProperty(fieldErr.getField());
                  errorModel.setRejectedValue(fieldErr.getRejectedValue());
                  errorModel.setMessage(fieldErr.getDefaultMessage());
                  return errorModel;
                })
            .toList();

    return responseBuilder.buildValidationErrorResponse(
        environment.getProperty(ExceptionMessage.VALIDATION_ERROR),
        environment.getProperty(ExceptionMessage.INVALID_REQUEST_PARAMS),
        validationErrors);
  }
}
