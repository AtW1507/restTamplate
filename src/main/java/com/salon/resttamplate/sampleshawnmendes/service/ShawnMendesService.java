package com.salon.resttamplate.sampleshawnmendes.service;

import com.salon.resttamplate.sampleshawnmendes.proxy.SampleServerShawnMendesResponse;
import com.salon.resttamplate.sampleshawnmendes.proxy.SampleShawnMenesServerProxy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
@Service
public class ShawnMendesService {
    @Autowired
    SampleShawnMenesServerProxy sampleShawnMenesServerClient;
    @Autowired
    ShawnMendesMapper shawnMendesMapper;

    public void testClient(){
        String postJsonSampleShawnMendesServer = sampleShawnMenesServerClient.postMakeRequest();
        String getJsonSampleShawnMendesServer = sampleShawnMenesServerClient.getMakeRequest();
        if(getJsonSampleShawnMendesServer!=null){
            SampleServerShawnMendesResponse sampleShawnMendesResponse = shawnMendesMapper.mapJsonToSampleShawnMendesResponse(getJsonSampleShawnMendesServer);
            System.out.println(sampleShawnMendesResponse);
        }


        sampleShawnMenesServerClient.deleteMakeRequest("0");
        String getJsonSamleShawnMendesServer2= sampleShawnMenesServerClient.getMakeRequest();

        if(postJsonSampleShawnMendesServer!=null){
            SampleServerShawnMendesResponse sampleShawnMendesResponse = shawnMendesMapper.mapJsonToSampleShawnMendesResponse(postJsonSampleShawnMendesServer);
            System.out.println(sampleShawnMendesResponse);
        }

        if(getJsonSamleShawnMendesServer2!=null){
            SampleServerShawnMendesResponse sampleShawnMendesResponse = shawnMendesMapper.mapJsonToSampleShawnMendesResponse(getJsonSamleShawnMendesServer2);
            System.out.println(sampleShawnMendesResponse);
        }
    }


}
