package com.spring.ai.using.search.common.constant;

/**
 * A constant class for storing all REST API URLs, base URL and its version.
 */
public final class ApiEndpoint {

  private ApiEndpoint() {}

  // BASE URL
  public static final String VERSION_1 = "v1/";

  // App Controller
  public static final String HEALTH = "health";

  // AI Controller
  public static final String AI_CHAT = VERSION_1 + "ai/chat";

  // Search Controller
  public static final String SEARCH_BASE = VERSION_1 + "search";
  public static final String SEARCH_DOCUMENTS = SEARCH_BASE + "/documents";
  public static final String SEARCH_QUERY = SEARCH_BASE + "/query";
}
