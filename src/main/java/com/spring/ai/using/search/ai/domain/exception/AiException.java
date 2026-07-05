package com.spring.ai.using.search.ai.domain.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Custom exception for AI related errors, carrying an error code and http status for consistent
 * error responses.
 */
@Getter
public class AiException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  private final String code;
  private final HttpStatus httpStatus;

  public AiException(String code, String message, HttpStatus httpStatus) {
    super(message);
    this.code = code;
    this.httpStatus = httpStatus;
  }
}
