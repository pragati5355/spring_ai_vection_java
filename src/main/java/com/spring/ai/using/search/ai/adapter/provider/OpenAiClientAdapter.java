package com.spring.ai.using.search.ai.adapter.provider;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.dto.AiResponse;
import com.spring.ai.using.search.ai.domain.enums.AiProviderType;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

/**
 * OpenAI implementation of {@link AbstractAiClient} using Spring AI's ChatClient.
 */
@Component
@RequiredArgsConstructor
public class OpenAiClientAdapter extends AbstractAiClient {

  @Qualifier("openAiChatClient")
  private final ChatClient chatClient;

  @Override
  public AiProviderType getProvider() {
    return AiProviderType.OPENAI;
  }

  @Override
  protected AiResponse doGenerate(AiRequest request) {

    ChatOptions chatOptions = ChatOptions.builder().model(request.getModel()).build();

    String response =
        chatClient.prompt(new Prompt(request.getPrompt(), chatOptions)).call().content();

    return AiResponse.builder()
        .response(response)
        .provider(getProvider())
        .model(request.getModel())
        .build();
  }
}
