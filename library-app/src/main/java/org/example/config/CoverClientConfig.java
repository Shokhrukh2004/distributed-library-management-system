package org.example.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
public class CoverClientConfig {

    @Value("${COVER_CONNECTION_TIMEOUT}")
    private int connectionTimeout;

    @Value("${COVER_READ_TIMEOUT}")
    private int readTimeout;

    @Bean
    public RestClient coverRestClient(RestClient.Builder builder,
                                      @Value("${cover.base-url}") String baseUrl) {

        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(connectionTimeout);
        requestFactory.setReadTimeout(readTimeout);

        return builder
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }
}
