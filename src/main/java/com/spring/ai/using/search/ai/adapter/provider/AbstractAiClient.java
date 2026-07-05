package com.spring.ai.using.search.ai.adapter.provider;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.dto.AiResponse;
import com.spring.ai.using.search.ai.domain.port.AiClientPort;

/**
 * Base implementation for AI clients. Provides a common {@code generate} entry point and delegates
 * the provider specific logic to {@code doGenerate}.
 */
public abstract class AbstractAiClient implements AiClientPort {

  @Override
  public AiResponse generate(AiRequest request) {

    AiResponse response = doGenerate(request);

    return new AiResponse(response.getResponse(), response.getProvider(), response.getModel());
  }

  protected abstract AiResponse doGenerate(AiRequest request);
}
