package com.salon.resttamplate;

import com.salon.resttamplate.Itunes.service.ItunesService;
import com.salon.resttamplate.sampleshawnmendes.service.ShawnMendesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class RestTemplateApplication {

    @Autowired
    ItunesService itunesService;
    @Autowired
    ShawnMendesService shawnMendesService;

    @Autowired
    ChuckNorrisJokesProxy chuckNorrisJokesClient;

    public static void main(String[] args) {
        SpringApplication.run(RestTemplateApplication.class, args);


        }
    @EventListener(ApplicationStartedEvent.class)
    public void run(){
        itunesService.fetchShawnMendesSongs();
        shawnMendesService.testClient();
    }




    @EventListener(ApplicationStartedEvent.class)
    public void makeRequestToJokesChuckNorris(){
        String response = chuckNorrisJokesClient.makeRequestJoke();
        System.out.println(response);
    }

}
