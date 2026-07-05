package com.spring.ai.using.search.common.constant;

/**
 * A constant class for storing all exception/error message keys. Values are resolved from
 * exception-message.properties.
 */
public final class ExceptionMessage {

  private ExceptionMessage() {}

  // General
  public static final String INTERNAL_SERVER_ERROR = "internal.server.error";

  // Mapper
  public static final String SOURCE_OR_DESTINATION_IS_NULL = "mapper.source.destination.is.null";

  // Validation
  public static final String VALIDATION_ERROR = "validation.error";
  public static final String INVALID_REQUEST_PARAMS = "invalid.request.params";
}
