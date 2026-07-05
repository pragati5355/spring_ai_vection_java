package com.spring.ai.using.search.ai.integration.pipeline.validation;

import com.spring.ai.using.search.ai.domain.constant.AiConstant;
import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.exception.AiException;
import java.util.Set;
import org.springframework.http.HttpStatus;

/**
 * Validates that the requested model is supported for the given provider.
 */
public class ModelValidationHandler extends AbstractAiValidationHandler {

  @Override
  public void handle(AiRequest request) {
    Set<String> allowedModels = AiConstant.ALLOWED_MODELS.get(request.getProvider());

    if (allowedModels == null || !allowedModels.contains(request.getModel())) {

      throw new AiException(
          AiConstant.ERROR_INVALID_MODEL,
          "Model " + request.getModel() + " is not supported for provider " + request.getProvider(),
          HttpStatus.BAD_REQUEST);
    }
  }
}
