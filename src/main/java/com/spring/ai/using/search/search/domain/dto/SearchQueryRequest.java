package com.spring.ai.using.search.search.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

/**
 * A semantic search request.
 *
 * <p>{@code query} is embedded and compared against stored vectors. {@code topK} caps the number of
 * results. {@code similarityThreshold} (0.0 - 1.0) filters out weak matches; higher is stricter.
 */
@Getter
@Setter
public class SearchQueryRequest {

  @NotBlank private String query;

  @Positive private Integer topK;

  private Double similarityThreshold;
}
