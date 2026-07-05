package com.spring.ai.using.search.ai.integration.pipeline.validation;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;

/**
 * Base handler implementing the chain of responsibility flow for AI request validation.
 */
public abstract class AbstractAiValidationHandler implements AiValidationHandler {

  private AiValidationHandler next;

  public void setNext(AiValidationHandler next) {
    this.next = next;
  }

  @Override
  public void validate(AiRequest request) {
    handle(request);
    if (next != null) {
      next.validate(request);
    }
  }

  protected abstract void handle(AiRequest request);
}
