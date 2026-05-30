package com.hospital.gateway_service.config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.cloud.gateway.filter.*;
import reactor.core.publisher.Mono;

import java.security.Key;

// @Component
// public class JwtFilter implements GlobalFilter {

//     private final JwtUtil jwtUtil;

//     public JwtFilter(JwtUtil jwtUtil) {
//         this.jwtUtil = jwtUtil;
//     }

//     private final Key SECRET_KEY = Keys.hmacShaKeyFor(
//             "myveryveryveryveryveryverysecretkey".getBytes()
//     );

//     @Override
//     public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

//         String path = exchange.getRequest().getURI().getPath();

//          // ✅ VERY IMPORTANT FIX
//         if (exchange.getRequest().getMethod().name().equals("OPTIONS")) {
//             return chain.filter(exchange);
//         }

//         // ✅ Allow auth APIs (no token needed)
//         if (path.contains("/auth") ||
//             path.contains("/v3/api-docs") ||
//             path.contains("/swagger-ui")) {
//             return chain.filter(exchange);
//         }

//         String authHeader = exchange.getRequest()
//                 .getHeaders()
//                 .getFirst("Authorization");

//         // ❌ Missing token
//         if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//             exchange.getResponse().setStatusCode(
//                     org.springframework.http.HttpStatus.UNAUTHORIZED
//             );
//             return exchange.getResponse().setComplete();
//         }

//         String token = authHeader.substring(7);

//         try {
//             // ✅ Validate token
//             Jwts.parserBuilder()
//                     .setSigningKey(SECRET_KEY)
//                     .build()
//                     .parseClaimsJws(token);

//             // ✅ Extract ROLE
//             String role = jwtUtil.extractRole(token);

//             // 🔐 ROLE-BASED ACCESS CONTROL

//             // // Patients API
//             // if (path.contains("/patients")) {
//             //     if (!(role.equals("PATIENT") || role.equals("ADMIN"))) {
//             //         exchange.getResponse().setStatusCode(
//             //                 org.springframework.http.HttpStatus.FORBIDDEN
//             //         );
//             //         return exchange.getResponse().setComplete();
//             //     }
//             // }

//             // // Doctors API
//             // if (path.startsWith("/doctors")) {
//             //     if (!(role.equals("DOCTOR") || role.equals("ADMIN"))) {
//             //         exchange.getResponse().setStatusCode(
//             //                 org.springframework.http.HttpStatus.FORBIDDEN
//             //         );
//             //         return exchange.getResponse().setComplete();
//             //     }
//             // }

//             // Patients API
//             if (path.contains("/patients")) {
//                 if (!(role.equals("PATIENT") || role.equals("ADMIN"))) {
//                     exchange.getResponse().setStatusCode(
//                             org.springframework.http.HttpStatus.FORBIDDEN
//                     );
//                     return exchange.getResponse().setComplete();
//                 }
//             }

//             // Doctors API
//             if (path.contains("/doctors")) {
//                 if (!(role.equals("DOCTOR") || role.equals("ADMIN"))) {
//                     exchange.getResponse().setStatusCode(
//                             org.springframework.http.HttpStatus.FORBIDDEN
//                     );
//                     return exchange.getResponse().setComplete();
//                 }
//             }

//         } catch (Exception e) {
//             exchange.getResponse().setStatusCode(
//                     org.springframework.http.HttpStatus.UNAUTHORIZED
//             );
//             return exchange.getResponse().setComplete();
//         }

//         return chain.filter(exchange);
//     }
// }


@Component
public class JwtFilter implements GlobalFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        // ✅ Allow OPTIONS (CORS fix)
        if (exchange.getRequest().getMethod().name().equals("OPTIONS")) {
            return chain.filter(exchange);
        }

        // ✅ Allow auth APIs
        if (path.contains("/auth")) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            exchange.getResponse().setStatusCode(
                    org.springframework.http.HttpStatus.UNAUTHORIZED
            );
            return exchange.getResponse().setComplete();
        }

        String token = authHeader.substring(7);

        // ✅ USE jwtUtil ONLY (no SECRET_KEY here)
        if (!jwtUtil.validateToken(token)) {
            exchange.getResponse().setStatusCode(
                    org.springframework.http.HttpStatus.UNAUTHORIZED
            );
            return exchange.getResponse().setComplete();
        }

        String role = jwtUtil.extractRole(token);

        // ✅ ROLE CHECK
        if (path.contains("/patients")) {
            if (!(role.equals("PATIENT") || role.equals("ADMIN"))) {
                exchange.getResponse().setStatusCode(
                        org.springframework.http.HttpStatus.FORBIDDEN
                );
                return exchange.getResponse().setComplete();
            }
        }

        if (path.contains("/doctors")) {
            if (!(role.equals("DOCTOR") || role.equals("ADMIN"))) {
                exchange.getResponse().setStatusCode(
                        org.springframework.http.HttpStatus.FORBIDDEN
                );
                return exchange.getResponse().setComplete();
            }
        }

        return chain.filter(exchange);
    }
}