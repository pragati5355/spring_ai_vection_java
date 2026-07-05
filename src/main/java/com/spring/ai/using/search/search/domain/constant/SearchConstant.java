package com.spring.ai.using.search.search.domain.constant;

/**
 * Centralised constants for the vector search module.
 */
public final class SearchConstant {

  private SearchConstant() {}

  // Defaults used when the request does not specify them
  public static final int DEFAULT_TOP_K = 4;
  public static final double DEFAULT_SIMILARITY_THRESHOLD = 0.0;

  // Error codes
  public static final String ERROR_INGEST_FAILURE = "SEARCH_INGEST_FAILURE";
  public static final String ERROR_QUERY_FAILURE = "SEARCH_QUERY_FAILURE";
}
