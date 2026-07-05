package com.spring.ai.using.search.ai.integration.factory;

import com.spring.ai.using.search.ai.domain.enums.AiProviderType;
import com.spring.ai.using.search.ai.domain.port.AiClientPort;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

/**
 * Provides the appropriate {@link AiClientPort} implementation for a given provider.
 */
@Component
public class AiClientFactory {

  private final Map<AiProviderType, AiClientPort> clientMap;

  public AiClientFactory(List<AiClientPort> clients) {
    this.clientMap =
        clients.stream().collect(Collectors.toMap(AiClientPort::getProvider, Function.identity()));
  }

  public AiClientPort getClient(AiProviderType provider) {
    return clientMap.get(provider);
  }
}
