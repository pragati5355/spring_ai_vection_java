package com.spring.ai.using.search.common.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom http error response model to return custom error code, validation errors and http status.
 */
@JsonInclude(Include.NON_NULL)
@Getter
@Setter
public class ErrorResponse<T> {

  private String message;

  private Integer status;

  private Instant timestamp;

  private String detail;

  private List<T> errors;

  public List<T> getErrors() {
    return errors == null ? null : new ArrayList<>(errors); // Defensive copy
  }

  public void setErrors(List<T> errors) {
    this.errors = errors == null ? null : new ArrayList<>(errors); // Defensive copy
  }
}
