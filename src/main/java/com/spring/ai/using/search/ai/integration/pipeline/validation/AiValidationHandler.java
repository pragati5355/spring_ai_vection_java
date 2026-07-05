package com.spring.ai.using.search.ai.integration.pipeline.validation;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;

/**
 * Contract for AI request validation handlers (chain of responsibility).
 */
public interface AiValidationHandler {

  void validate(AiRequest request);
}
