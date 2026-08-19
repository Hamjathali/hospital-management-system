package com.hospital.doctor_service.config;

import io.grpc.ServerBuilder;
import io.grpc.protobuf.services.ProtoReflectionService;
import net.devh.boot.grpc.server.serverfactory.GrpcServerConfigurer;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcConfig implements GrpcServerConfigurer {

    @Override
    public void accept(ServerBuilder<?> serverBuilder) {
        serverBuilder.addService(ProtoReflectionService.newInstance());
    }
}