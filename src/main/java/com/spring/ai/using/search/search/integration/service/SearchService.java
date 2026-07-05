package com.spring.ai.using.search.search.integration.service;

import com.spring.ai.using.search.search.domain.dto.DocumentRequest;
import com.spring.ai.using.search.search.domain.dto.IngestResponse;
import com.spring.ai.using.search.search.domain.dto.SearchQueryRequest;
import com.spring.ai.using.search.search.domain.dto.SearchResult;
import java.util.List;

/**
 * Contract for the vector embeddings search feature: ingesting documents into the vector store and
 * running semantic similarity search over them.
 */
public interface SearchService {

  /**
   * Embeds and stores the given documents in the vector store.
   *
   * @param documents documents to embed and persist
   * @return the number stored and their generated ids
   */
  IngestResponse ingest(List<DocumentRequest> documents);

  /**
   * Runs a semantic similarity search against the stored embeddings.
   *
   * @param request the query, result cap and similarity threshold
   * @return the matching documents ordered by relevance
   */
  List<SearchResult> search(SearchQueryRequest request);
}
