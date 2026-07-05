package com.spring.ai.using.search.ai.adapter.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;

/**
 * Spring configuration that exposes a ChatClient backed by the OpenAI chat model.
 */
@Configuration
public class SpringAiChatClientConfig {

  @Bean
  public ChatClient openAiChatClient(@NonNull OpenAiChatModel chatModel) {
    return ChatClient.create(chatModel);
  }
}
