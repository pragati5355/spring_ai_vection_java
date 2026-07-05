package com.spring.ai.using.search.common.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Health check response model for returning application and version details.
 */
@Getter
@Setter
@Builder
public class HealthCheck {

  private String appName;

  private String appVersion;

  private String groupId;

  private String artifactId;

  private String javaVersion;

  private String springBootVersion;
}
