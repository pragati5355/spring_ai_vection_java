package com.spring.ai.using.search.common.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom http success response model to return any type of generic data with status code and
 * message.
 */
@JsonInclude(Include.NON_NULL)
@Getter
@Setter
public class SuccessResponse<T> {

  private String message;

  private Integer status;

  private T data;

  private Instant timestamp;
}
