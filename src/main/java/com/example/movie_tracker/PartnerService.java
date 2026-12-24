package com.example.movie_tracker;

import java.time.Duration;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PartnerService {
    private final String url;
    private final RestClient client;

    public PartnerService(@Value("${PARTNER_API_URL:}") String url) {
        this.url = url;

        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(5));
        factory.setReadTimeout(Duration.ofSeconds(10));

        this.client = RestClient.builder()
                .requestFactory(factory)
                .build();
    }

    public List<PartnerBook> fetch() {
        if (url.isBlank()) return null;

        try {
            return client.get()
                    .uri(url)
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<PartnerBook>>() {});
        } catch (Exception e) {
            return null;
        }
    }
}