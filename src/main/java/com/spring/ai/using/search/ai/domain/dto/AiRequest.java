package com.spring.ai.using.search.ai.domain.dto;

import com.spring.ai.using.search.ai.domain.enums.AiProviderType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

/**
 * AI chat request payload.
 */
@Getter
public class AiRequest {

  @NotBlank private String prompt;

  @NotNull private AiProviderType provider;

  @NotBlank private String model;
}
