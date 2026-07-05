package com.spring.ai.using.search.common.controller;

import com.spring.ai.using.search.common.constant.ApiEndpoint;
import com.spring.ai.using.search.common.constant.AppConstant;
import com.spring.ai.using.search.common.constant.ResponseMessage;
import com.spring.ai.using.search.common.model.HealthCheck;
import com.spring.ai.using.search.common.model.SuccessResponse;
import com.spring.ai.using.search.common.util.CustomResponseBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Health check controller returning application and version details.
 */
@RestController
@RequiredArgsConstructor
public class AppController {

  private final Environment environment;

  private final CustomResponseBuilder responseBuilder;

  @GetMapping(ApiEndpoint.HEALTH)
  public ResponseEntity<SuccessResponse<HealthCheck>> healthCheck() {

    HealthCheck healthCheck =
        HealthCheck.builder()
            .appName(environment.getProperty(AppConstant.APP_NAME))
            .appVersion(environment.getProperty(AppConstant.APP_VERSION))
            .artifactId(environment.getProperty(AppConstant.APP_ARTIFACT_ID))
            .groupId(environment.getProperty(AppConstant.APP_GROUP_ID))
            .javaVersion(environment.getProperty(AppConstant.APP_JAVA_VERSION))
            .springBootVersion(environment.getProperty(AppConstant.APP_SPRING_BOOT_VERSION))
            .build();

    return responseBuilder.buildSuccessResponse(
        environment.getProperty(ResponseMessage.SUCCESS), healthCheck, HttpStatus.OK);
  }
}
