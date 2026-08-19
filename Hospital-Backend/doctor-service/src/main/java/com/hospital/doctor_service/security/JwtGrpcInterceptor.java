package com.hospital.doctor_service.security;

import io.grpc.*;
import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;
import org.springframework.stereotype.Component;

@Component
@GrpcGlobalServerInterceptor
public class JwtGrpcInterceptor implements ServerInterceptor {

    private final JwtUtil jwtUtil;

    public JwtGrpcInterceptor(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
            ServerCall<ReqT, RespT> call,
            Metadata headers,
            ServerCallHandler<ReqT, RespT> next) {

        String authHeader = headers.get(
                Metadata.Key.of("Authorization",
                        Metadata.ASCII_STRING_MARSHALLER));

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            call.close(
                    Status.UNAUTHENTICATED.withDescription("JWT Token Missing"),
                    new Metadata());
            return new ServerCall.Listener<>() {};
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token)) {
            call.close(
                    Status.UNAUTHENTICATED.withDescription("Invalid JWT"),
                    new Metadata());
            return new ServerCall.Listener<>() {};
        }

        // Role Check
        String role = jwtUtil.extractRole(token);

        if (!"ADMIN".equals(role) && !"DOCTOR".equals(role)) {
            call.close(
                    Status.PERMISSION_DENIED.withDescription("ADMIN or DOCTOR Role Required"),
                    new Metadata());
            return new ServerCall.Listener<>() {};
        }

        return next.startCall(call, headers);
    }
}