package com.spring.ai.using.search.common.model;

import lombok.Getter;
import lombok.Setter;

/**
 * Response model class used to return validation field error messages and value.
 */
@Getter
@Setter
public class ValidationErrorModel {

  private String property;

  private String message;

  private Object rejectedValue;
}
