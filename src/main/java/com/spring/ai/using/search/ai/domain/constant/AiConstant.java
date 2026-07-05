package com.spring.ai.using.search.ai.domain.constant;

import com.spring.ai.using.search.ai.domain.enums.AiProviderType;
import java.util.Map;
import java.util.Set;

/**
 * Centralised AI constants: error codes and the set of allowed models per provider.
 */
public final class AiConstant {

  private AiConstant() {}

  public static final String ERROR_INVALID_MODEL = "AI_INVALID_MODEL";
  public static final String ERROR_INVALID_REQUEST = "AI_INVALID_REQUEST";
  public static final String ERROR_PROVIDER_TIMEOUT = "AI_PROVIDER_TIMEOUT";
  public static final String ERROR_PROVIDER_FAILURE = "AI_PROVIDER_FAILURE";

  public static final Map<AiProviderType, Set<String>> ALLOWED_MODELS =
      Map.of(AiProviderType.OPENAI, Set.of("gpt-4o", "gpt-4o-mini", "gpt-4-turbo"));
}
