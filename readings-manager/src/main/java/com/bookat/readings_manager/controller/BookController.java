package com.bookat.readings_manager.controller;

import com.bookat.readings_manager.dto.BookApiDTO;
import com.bookat.readings_manager.services.BookApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    private final BookApiService bookApiService;

    @GetMapping
    public BookApiDTO searchBookByName(@RequestParam String search){

        return bookApiService.getBookSearchResults(search.strip().toLowerCase());
    }

}
