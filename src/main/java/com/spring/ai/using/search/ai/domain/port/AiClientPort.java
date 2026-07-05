package com.spring.ai.using.search.ai.domain.port;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.dto.AiResponse;
import com.spring.ai.using.search.ai.domain.enums.AiProviderType;

/**
 * Port defining the contract for generating AI responses per provider.
 */
public interface AiClientPort {

  AiResponse generate(AiRequest request);

  AiProviderType getProvider();
}
