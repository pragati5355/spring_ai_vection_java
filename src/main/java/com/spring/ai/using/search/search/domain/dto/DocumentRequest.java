package com.spring.ai.using.search.search.domain.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;

/**
 * A single document to be embedded and stored in the vector store.
 *
 * <p>{@code content} is the text that gets converted into an embedding vector. {@code metadata} is
 * arbitrary key/value data stored alongside the vector and returned with search results (e.g.
 * source, category, author).
 */
@Getter
@Setter
public class DocumentRequest {

  @NotBlank private String content;

  private Map<String, Object> metadata;
}
