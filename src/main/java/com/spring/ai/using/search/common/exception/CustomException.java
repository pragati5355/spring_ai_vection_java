package com.spring.ai.using.search.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * Custom runtime exception that carries a message, optional detail and an http status.
 */
@Getter
public class CustomException extends RuntimeException {

  private static final long serialVersionUID = 1L;

  private final HttpStatus httpStatus;

  private final String detail;

  public CustomException(String message, String detail, HttpStatus httpStatus) {
    super(message);
    this.httpStatus = httpStatus;
    this.detail = detail;
  }

  public CustomException(String message, HttpStatus httpStatus) {
    super(message);
    this.httpStatus = httpStatus;
    this.detail = null;
  }

  public CustomException(String message) {
    super(message);
    this.httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
    this.detail = null;
  }

  public CustomException(String message, String detail) {
    super(message);
    this.httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
    this.detail = detail;
  }
}
