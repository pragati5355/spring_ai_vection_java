package com.spring.ai.using.search;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Full-context smoke test.
 *
 * <p>Disabled by default because loading the context starts the OpenAI embedding model and the
 * PGVector store, which require {@code OPENAI_API_KEY} and a running Postgres instance (see
 * docker-compose.yml). Remove {@link Disabled} once those are available to run it.
 */
@Disabled("Requires OPENAI_API_KEY and a running pgvector Postgres instance")
@SpringBootTest
class ApplicationTests {

  @Test
  void contextLoads() {}
}
