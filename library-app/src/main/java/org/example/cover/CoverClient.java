package org.example.cover;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class CoverClient {

    private final Logger log = LoggerFactory.getLogger(CoverClient.class);
    private final RestClient coverRestClient;

    public CoverClient(RestClient coverRestClient) {
        this.coverRestClient = coverRestClient;
    }

    public String getCoverUrl(int bookId) {
        try{
            CoverResponse response = coverRestClient.get()
                    .uri("/covers/{bookId}", bookId)
                    .retrieve()
                    .body(CoverResponse.class);

            return response.coverUrl();
        } catch (RestClientException e) {
            log.warn("Cover unavailable for book {}: {}", bookId, e.getMessage());
            return null;
        }

    }
}
