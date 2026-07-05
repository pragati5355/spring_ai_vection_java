package com.spring.ai.using.search.common.config;

import java.util.List;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * Application level beans: global CORS configuration and ModelMapper.
 */
@Configuration
public class AppConfig {

  @Value("${app.cors.allowed.origins}")
  private List<String> allowedOrigins;

  @Value("${app.cors.allowed.headers}")
  private List<String> allowedHeaders;

  @Value("${app.cors.allowed.methods}")
  private List<String> allowedMethods;

  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration configuration = new CorsConfiguration();
    configuration.setAllowCredentials(Boolean.TRUE);

    configuration.setAllowedMethods(allowedMethods);
    configuration.setAllowedOrigins(allowedOrigins);
    configuration.setAllowedHeaders(allowedHeaders);
    configuration.setExposedHeaders(allowedHeaders);

    configuration.setMaxAge(3600L);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", configuration);

    return source;
  }

  @Bean
  public ModelMapper modelMapper() {
    ModelMapper modelMapper = new ModelMapper();
    modelMapper.getConfiguration().setAmbiguityIgnored(true);
    modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

    return modelMapper;
  }
}
