package com.salon.resttamplate.Itunes.service;

import com.salon.resttamplate.Itunes.proxy.ItunesResponse;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;
@Component
class ItunesMapper {


    ItunesResponse mapJsonToItunesResponse(String json) {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(json, ItunesResponse.class);
    }
}
