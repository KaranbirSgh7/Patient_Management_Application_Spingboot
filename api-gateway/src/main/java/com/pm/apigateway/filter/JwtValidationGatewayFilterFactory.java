package com.pm.apigateway.filter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.reactive.LoadBalancerWebClientBuilderBeanPostProcessor;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class JwtValidationGatewayFilterFactory extends AbstractGatewayFilterFactory {

    private final WebClient client;
    private final String authServiceUrl;

    public JwtValidationGatewayFilterFactory(WebClient.Builder builder, @Value("${auth.service.url}") String authServiceUrl) {
        this.authServiceUrl = authServiceUrl;
        this.client = builder.baseUrl(authServiceUrl).build();
    }

    @Override
    public GatewayFilter apply(Object config) {
        return (exchange, chain) ->
        {
            String token= exchange.getRequest().getHeaders().getFirst("Authorization");

            if(token==null || !token.startsWith("Bearer ")){
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            return client.get()
                    .uri("/validate")
                    .header("Authorization",token)
                    .retrieve()
                    .toBodilessEntity()
                    .then(chain.filter(exchange));


        };
    }
}
