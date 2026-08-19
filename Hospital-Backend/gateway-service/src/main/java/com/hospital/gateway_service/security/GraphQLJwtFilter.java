package com.hospital.gateway_service.security;

import com.hospital.gateway_service.config.JwtUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;

import reactor.core.publisher.Mono;

@Component
public class GraphQLJwtFilter implements WebFilter {

    private final JwtUtil jwtUtil;

    public GraphQLJwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange,
                             WebFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // Only intercept GraphQL
        if (!path.equals("/graphql")) {
            return chain.filter(exchange);
        }

        System.out.println("====== GRAPHQL JWT FILTER ======");

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {

            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token)) {

            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String username = jwtUtil.extractUsername(token);
        String role = jwtUtil.extractRole(token);
        Long patientId = jwtUtil.extractPatientId(token);

        System.out.println("USER : " + username);
        System.out.println("ROLE : " + role);

        ServerWebExchange modifiedExchange = exchange.mutate()
                .request(exchange.getRequest()
                        .mutate()
                        .header("X-Username", username)
                        .header("X-Role", role)
                        .header("X-Patient-Id", String.valueOf(patientId))
                        .build())
                .build();

        return chain.filter(modifiedExchange);
    }
}