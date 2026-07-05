package com.spring.ai.using.search.ai.integration.service;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.dto.AiResponse;

/**
 * Orchestrates AI generation by delegating to the provider-specific client.
 */
public interface AiService {

  AiResponse generate(AiRequest request);
}
