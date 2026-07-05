package com.spring.ai.using.search.ai.integration.service;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.dto.AiResponse;
import com.spring.ai.using.search.ai.domain.port.AiClientPort;
import com.spring.ai.using.search.ai.integration.factory.AiClientFactory;
import com.spring.ai.using.search.ai.integration.pipeline.validation.AiValidationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Default {@link AiService} implementation: validates the request, resolves the provider client via
 * the factory, and delegates generation.
 */
@Service
@RequiredArgsConstructor
public class AiServiceImpl implements AiService {

  private final AiClientFactory factory;

  @Qualifier("aiValidationHandler")
  private final AiValidationHandler aiValidationHandler;

  @Override
  public AiResponse generate(AiRequest request) {

    aiValidationHandler.validate(request);

    AiClientPort client = factory.getClient(request.getProvider());

    return client.generate(request);
  }
}
