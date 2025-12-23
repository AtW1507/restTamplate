package com.salon.resttamplate.sampleshawnmendes.proxy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class SampleShawnMenesServerProxy {

  @Autowired
    RestTemplate restTemplate;

  @Value("${sample-shawn-mendes-server.services.url}")
    String url;

  @Value("${sample-shawn-mendes-server.services.port}")
  int port;


public String postMakeRequest(){
    UriComponentsBuilder builder = UriComponentsBuilder
            .newInstance()
            .scheme("http")
            .host(url)
            .path("/shawn/songs")
            .port(port);
    HttpHeaders httpHeaders = new HttpHeaders();
    httpHeaders.add("requestId", "1234567890");
    SampleShawnMendesRequest requestBody = new SampleShawnMendesRequest("dddddd");
    HttpEntity<SampleShawnMendesRequest> httpEntity = new HttpEntity<>(requestBody, httpHeaders);

    try{
        ResponseEntity<String> response = restTemplate.exchange(
                builder.build().toUri(),
                HttpMethod.POST,
                httpEntity,
                String.class
        );
        return response.getBody();
    }catch (RestClientResponseException exception){
        System.out.println(exception.getStatusText() + " " + exception.getStatusCode().value());
    }catch (RestClientException exception){
        System.out.println(exception.getMessage());
    }
    return null;
    }


    public String getMakeRequest(){
        UriComponentsBuilder builder = UriComponentsBuilder
                .newInstance()
                .scheme("http")
                .host(url)
                .path("/shawn/songs")
                .port(port);

        try{
            ResponseEntity<String> response = restTemplate.exchange(
                    builder.build().toUri(),
                    HttpMethod.GET,
                    null,
                    String.class
            );
            return response.getBody();
        }catch (RestClientResponseException exception){
            System.out.println(exception.getStatusText() + " " + exception.getStatusCode().value());
        }catch (RestClientException exception){
            System.out.println(exception.getMessage());
        }
        return null;
    }
    public String deleteMakeRequest(String id){
        UriComponentsBuilder builder = UriComponentsBuilder
                .newInstance()
                .scheme("http")
                .host(url)
                .port(port)
                .path("/shawn/songs/" + id);



        try{
            ResponseEntity<String> response = restTemplate.exchange(
                    builder.build().toUri(),
                    HttpMethod.DELETE,
                    null,
                    String.class
            );
            return response.getBody();
        }catch (RestClientResponseException exception){
            System.out.println(exception.getStatusText() + " " + exception.getStatusCode().value());
        }catch (RestClientException exception){
            System.out.println(exception.getMessage());
        }
        return null;
    }
}

