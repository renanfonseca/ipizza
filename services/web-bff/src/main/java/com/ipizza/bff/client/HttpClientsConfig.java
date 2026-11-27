package com.ipizza.bff.config;

import com.ipizza.bff.client.AuthClient;
import com.ipizza.bff.client.MenuClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpClientsConfig {

    @Bean
    public HttpServiceProxyFactory proxyFactory(@Value("${gateway.url}") String gatewayUrl) {
        RestClient restClient = RestClient.builder().baseUrl(gatewayUrl).build();
        return HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build();
    }

    @Bean
    public AuthClient authClient(HttpServiceProxyFactory factory) {
        return factory.createClient(AuthClient.class);
    }

    @Bean
    public MenuClient menuClient(HttpServiceProxyFactory factory) {
        return factory.createClient(MenuClient.class);
    }

    @Bean
    public com.ipizza.bff.client.OrderClient orderClient() {
        var restClient = org.springframework.web.client.RestClient.builder()
                .baseUrl("http://localhost:8080")
                .build();
        var factory = org.springframework.web.service.invoker.HttpServiceProxyFactory
                .builderFor(org.springframework.web.client.support.RestClientAdapter.create(restClient))
                .build();
        return factory.createClient(com.ipizza.bff.client.OrderClient.class);
    }


}
