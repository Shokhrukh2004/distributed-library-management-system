package org.example.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class CoverClientConfig {

    @Bean
    public RestClient coverRestClient(RestClient.Builder builder,
                                      @Value("${cover.base-url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}
