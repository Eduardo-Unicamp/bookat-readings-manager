package com.bookat.readings_manager.services;

import com.bookat.readings_manager.dto.BookApiDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class BookApiService {
    private final WebClient webClient;

    @Value("${BOOKS_API_KEY}")
    private String apiKey;


public BookApiService(

        @Value("${BOOKS_API_URL}") String apiUrl
){

    this.webClient = WebClient.builder().baseUrl(apiUrl).build();
}

    public BookApiDTO getBookSearchResults(String searchString){
        BookApiDTO response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("q",searchString)
                        .queryParam("key",apiKey)
                        .build())
                .retrieve()
                .bodyToMono(BookApiDTO.class).block();
        return response;
    }


}
