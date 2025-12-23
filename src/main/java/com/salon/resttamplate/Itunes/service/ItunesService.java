package com.salon.resttamplate.Itunes.service;

import com.salon.resttamplate.Itunes.proxy.ItunesProxy;
import com.salon.resttamplate.Itunes.proxy.ItunesResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
@Service
public class ItunesService {
    @Autowired
    ItunesProxy iTunesClient;
    @Autowired
    ItunesMapper itunesMapper;

    public void fetchShawnMendesSongs(){
        String json = iTunesClient.makeShawnMendesRequest("shawnmendes", 5
        );

        if(json!=null){
            ItunesResponse shawnMendesResponse = itunesMapper.mapJsonToItunesResponse(json);
            System.out.println(shawnMendesResponse);
        }
    }


}
