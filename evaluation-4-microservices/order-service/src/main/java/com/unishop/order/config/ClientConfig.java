package com.unishop.order.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

// Sets up the RestClient we use to talk to product-service.
@Configuration
public class ClientConfig {

    @Bean
    public RestClient produitClient(@Value("${produit.url}") String url) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(1000);   // wait at most 1s to connect
        factory.setReadTimeout(2000);      // and at most 2s to read the response
        return RestClient.builder().baseUrl(url).requestFactory(factory).build();
    }
}
