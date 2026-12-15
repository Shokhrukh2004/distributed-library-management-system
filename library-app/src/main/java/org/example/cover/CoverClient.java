package org.example.cover;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CoverClient {

    private final RestClient coverRestClient;

    public CoverClient(RestClient coverRestClient) {
        this.coverRestClient = coverRestClient;
    }

    public String getCoverUrl(int bookId) {
        CoverResponse response = coverRestClient.get()
                .uri("/covers/{bookId}", bookId)
                .retrieve()
                .body(CoverResponse.class);

        return response.coverUrl();
    }
}
