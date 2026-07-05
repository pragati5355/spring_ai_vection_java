package com.spring.ai.using.search.search.controller;

import com.spring.ai.using.search.common.constant.ApiEndpoint;
import com.spring.ai.using.search.common.constant.ResponseMessage;
import com.spring.ai.using.search.common.model.SuccessResponse;
import com.spring.ai.using.search.common.util.CustomResponseBuilder;
import com.spring.ai.using.search.search.domain.dto.DocumentRequest;
import com.spring.ai.using.search.search.domain.dto.IngestResponse;
import com.spring.ai.using.search.search.domain.dto.SearchQueryRequest;
import com.spring.ai.using.search.search.domain.dto.SearchResult;
import com.spring.ai.using.search.search.integration.service.SearchService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing the vector embeddings search feature: ingest documents and run semantic
 * search over them.
 */
@RestController
@RequiredArgsConstructor
public class SearchController {

  private final Environment environment;

  private final CustomResponseBuilder responseBuilder;

  private final SearchService searchService;

  /**
   * Ingests one or more documents: each is embedded and stored in the vector store.
   */
  @PostMapping(ApiEndpoint.SEARCH_DOCUMENTS)
  public ResponseEntity<SuccessResponse<IngestResponse>> ingest(
      @RequestBody @Valid List<@Valid DocumentRequest> documents) {

    IngestResponse ingestResponse = searchService.ingest(documents);

    return responseBuilder.buildSuccessResponse(
        environment.getProperty(ResponseMessage.SUCCESS), ingestResponse, HttpStatus.CREATED);
  }

  /**
   * Runs a semantic similarity search over the previously ingested documents.
   */
  @PostMapping(ApiEndpoint.SEARCH_QUERY)
  public ResponseEntity<SuccessResponse<List<SearchResult>>> search(
      @RequestBody @Valid SearchQueryRequest request) {

    List<SearchResult> results = searchService.search(request);

    return responseBuilder.buildSuccessResponse(
        environment.getProperty(ResponseMessage.SUCCESS), results, HttpStatus.OK);
  }
}
