package com.spring.ai.using.search.search.integration.service;

import com.spring.ai.using.search.search.domain.constant.SearchConstant;
import com.spring.ai.using.search.search.domain.dto.DocumentRequest;
import com.spring.ai.using.search.search.domain.dto.IngestResponse;
import com.spring.ai.using.search.search.domain.dto.SearchQueryRequest;
import com.spring.ai.using.search.search.domain.dto.SearchResult;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

/**
 * Default {@link SearchService} implementation backed by a Spring AI {@link VectorStore}.
 *
 * <p>On ingest, each document's text is converted into an embedding vector (via the configured
 * OpenAI embedding model) and stored together with its metadata. On search, the query text is
 * embedded and compared against the stored vectors using cosine similarity, returning the closest
 * matches.
 */
@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService {

  private final VectorStore vectorStore;

  @Override
  public IngestResponse ingest(List<DocumentRequest> documents) {

    List<Document> springDocuments =
        documents.stream()
            .map(
                request -> {
                  Map<String, Object> metadata =
                      request.getMetadata() == null ? Map.of() : request.getMetadata();
                  return new Document(request.getContent(), metadata);
                })
            .toList();

    // Embeds each document and upserts it into the vector store.
    vectorStore.add(springDocuments);

    List<String> ids = springDocuments.stream().map(Document::getId).toList();

    return IngestResponse.builder().ingestedCount(ids.size()).ids(ids).build();
  }

  @Override
  public List<SearchResult> search(SearchQueryRequest request) {

    int topK = request.getTopK() == null ? SearchConstant.DEFAULT_TOP_K : request.getTopK();
    double threshold =
        request.getSimilarityThreshold() == null
            ? SearchConstant.DEFAULT_SIMILARITY_THRESHOLD
            : request.getSimilarityThreshold();

    SearchRequest searchRequest =
        SearchRequest.builder()
            .query(request.getQuery())
            .topK(topK)
            .similarityThreshold(threshold)
            .build();

    List<Document> results = vectorStore.similaritySearch(searchRequest);
    if (results == null) {
      return List.of();
    }

    return results.stream()
        .map(
            document ->
                SearchResult.builder()
                    .id(document.getId())
                    .content(document.getText())
                    .score(document.getScore())
                    .metadata(document.getMetadata())
                    .build())
        .toList();
  }
}
