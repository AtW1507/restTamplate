package com.salon.resttamplate.sampleshawnmendes.service;

import com.salon.resttamplate.sampleshawnmendes.proxy.SampleServerShawnMendesResponse;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;
@Component
class ShawnMendesMapper {
    SampleServerShawnMendesResponse mapJsonToSampleShawnMendesResponse(String json) {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readValue(json, SampleServerShawnMendesResponse.class);
    }
}
