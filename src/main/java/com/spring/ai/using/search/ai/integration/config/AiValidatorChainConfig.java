package com.spring.ai.using.search.ai.integration.config;

import com.spring.ai.using.search.ai.integration.pipeline.validation.AiValidationHandler;
import com.spring.ai.using.search.ai.integration.pipeline.validation.ModelValidationHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Wires the AI request validation chain.
 */
@Configuration
public class AiValidatorChainConfig {

  @Bean
  public AiValidationHandler aiValidationHandler() {
    return new ModelValidationHandler();
  }
}
