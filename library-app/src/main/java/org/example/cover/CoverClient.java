package org.example.cover;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CoverClient {

    private final Logger log = LoggerFactory.getLogger(CoverClient.class);
    private final RestClient coverRestClient;

    public CoverClient(RestClient coverRestClient) {
        this.coverRestClient = coverRestClient;
    }

    @CircuitBreaker(name = "cover", fallbackMethod = "noCover")
    public String getCoverUrl(int bookId) {

        CoverResponse response = coverRestClient.get()
                .uri("/covers/{bookId}", bookId)
                .retrieve()
                .body(CoverResponse.class);

        return response.coverUrl();
    }

    private String noCover(int bookId, Throwable cause) {
        log.warn("No cover for book {} ({})", bookId, cause.getClass().getSimpleName());
        return null;
    }
}
