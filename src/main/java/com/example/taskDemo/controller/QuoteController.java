package com.example.taskDemo.controller;

import com.example.taskDemo.model.Quote;
import com.example.taskDemo.service.QuoteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/insurance-quote")
public class QuoteController {
    private  final QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping("/{id}")
    public Quote getQuote(@PathVariable Long id) {
        return quoteService.quoteById(id);
    }

    @PostMapping
    public Quote createQuote(@RequestBody Quote quote) {
        return quoteService.saveQuote(quote);
    }
}
