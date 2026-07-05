package com.spring.ai.using.search.search.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Result of an ingest operation: how many documents were stored and their generated ids.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@JsonInclude(Include.NON_NULL)
public class IngestResponse {

  private int ingestedCount;

  private List<String> ids;
}
