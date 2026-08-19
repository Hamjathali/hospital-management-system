package com.hospital.gateway_service.graphql;

import org.springframework.graphql.server.WebGraphQlInterceptor;
import org.springframework.graphql.server.WebGraphQlRequest;
import org.springframework.graphql.server.WebGraphQlResponse;
import org.springframework.stereotype.Component;

import reactor.core.publisher.Mono;

@Component
public class GraphQLInterceptor implements WebGraphQlInterceptor {

    @Override
    public Mono<WebGraphQlResponse> intercept(
            WebGraphQlRequest request,
            Chain chain) {

        String username = request.getHeaders().getFirst("X-Username");
        String role = request.getHeaders().getFirst("X-Role");
        String patientId = request.getHeaders().getFirst("X-Patient-Id");

        request.configureExecutionInput((executionInput, builder) ->
                builder
                        .graphQLContext(context -> {
                            context.put("username", username);
                            context.put("role", role);
                            context.put("patientId", patientId);
                        })
                        .build());

        return chain.next(request);
    }
}