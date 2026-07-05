package com.spring.ai.using.search;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

/**
 * Application entry point.
 */
@SpringBootApplication
@PropertySource("classpath:exception-message.properties")
@PropertySource("classpath:response-message.properties")
public class Application {

  public static void main(String[] args) {
    SpringApplication.run(Application.class, args);
  }
}
