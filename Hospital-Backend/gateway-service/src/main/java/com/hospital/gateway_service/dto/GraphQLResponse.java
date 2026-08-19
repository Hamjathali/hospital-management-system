package com.hospital.gateway_service.dto;

import java.util.Map;

import lombok.Data;

@Data
public class GraphQLResponse {

    private Map<String, Object> data;

}