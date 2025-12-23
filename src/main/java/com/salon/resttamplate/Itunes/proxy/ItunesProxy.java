package com.salon.resttamplate.Itunes.proxy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;

@Component
public class ItunesProxy {
    @Autowired
    RestTemplate restTemplate;




    @Value("${shawnmendes.services.url}")
    String url;

    public String makeShawnMendesRequest(String term, Integer limit){
        String uri = url +  "/search?term=" + term + "&limit=" + limit;
        return makeRequest(uri);

    }

    private String makeRequest(String uri){
        try {
            ResponseEntity<String> response = getExchange(uri);
            return response.getBody();
        }catch (RestClientResponseException exception){
            System.out.println(exception.getStatusText()+ " "+ exception.getStatusCode().value());
        }catch (RestClientException exception){
            System.out.println(exception.getMessage());
        }
        return null;
    }

    private ResponseEntity<String> getExchange(final String uri) {
        return restTemplate.exchange(
                uri,
                HttpMethod.GET,
                null,
                String.class
        );
    }




}
