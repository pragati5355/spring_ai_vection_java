package com.spring.ai.using.search.ai.controller;

import com.spring.ai.using.search.ai.domain.dto.AiRequest;
import com.spring.ai.using.search.ai.domain.dto.AiResponse;
import com.spring.ai.using.search.ai.integration.service.AiService;
import com.spring.ai.using.search.common.constant.ApiEndpoint;
import com.spring.ai.using.search.common.constant.ResponseMessage;
import com.spring.ai.using.search.common.model.SuccessResponse;
import com.spring.ai.using.search.common.util.CustomResponseBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing the AI chat endpoint.
 */
@RestController
@RequiredArgsConstructor
public class AiController {

  private final Environment environment;

  private final CustomResponseBuilder responseBuilder;

  private final AiService aiService;

  @PostMapping(ApiEndpoint.AI_CHAT)
  public ResponseEntity<SuccessResponse<AiResponse>> aiChat(
      @RequestBody @Valid AiRequest aiRequest) {

    AiResponse aiResponse = aiService.generate(aiRequest);

    return responseBuilder.buildSuccessResponse(
        environment.getProperty(ResponseMessage.SUCCESS), aiResponse, HttpStatus.OK);
  }
}
