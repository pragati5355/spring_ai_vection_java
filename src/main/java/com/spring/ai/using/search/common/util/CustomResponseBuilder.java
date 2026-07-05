package com.spring.ai.using.search.common.util;

import com.spring.ai.using.search.common.model.ErrorResponse;
import com.spring.ai.using.search.common.model.SuccessResponse;
import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

/**
 * Component used to build response entities for success, error and validation responses.
 */
@Component
public class CustomResponseBuilder {

  public <T> ResponseEntity<SuccessResponse<T>> buildSuccessResponse(
      String message, T data, HttpStatus httpStatus) {

    SuccessResponse<T> response = new SuccessResponse<>();
    response.setStatus(httpStatus.value());
    response.setData(data);
    response.setMessage(message);
    response.setTimestamp(Instant.now());

    return new ResponseEntity<>(response, httpStatus);
  }

  public <T> ResponseEntity<ErrorResponse<T>> buildErrorResponse(
      String message, String detail, HttpStatus httpStatus, List<T> errors) {

    ErrorResponse<T> errorResponse = new ErrorResponse<>();
    errorResponse.setStatus(httpStatus.value());
    errorResponse.setMessage(message);
    errorResponse.setTimestamp(Instant.now());
    errorResponse.setDetail(detail);
    errorResponse.setErrors(errors);

    return new ResponseEntity<>(errorResponse, httpStatus);
  }

  public <T> ResponseEntity<Object> buildValidationErrorResponse(
      String message, String detail, List<T> validationErrorModels) {

    ErrorResponse<T> errorResponse = new ErrorResponse<>();
    errorResponse.setStatus(HttpStatus.BAD_REQUEST.value());
    errorResponse.setMessage(message);
    errorResponse.setTimestamp(Instant.now());
    errorResponse.setDetail(detail);
    errorResponse.setErrors(validationErrorModels);

    return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
  }
}
