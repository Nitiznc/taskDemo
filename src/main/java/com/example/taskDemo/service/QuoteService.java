package com.example.taskDemo.service;

import com.example.taskDemo.model.Quote;
import com.example.taskDemo.repository.QuoteRepository;
import org.springframework.stereotype.Service;

@Service
public class QuoteService {
    private final QuoteRepository quoteRepository;

    public QuoteService(QuoteRepository quoteRepository) {
        this.quoteRepository = quoteRepository;
    }

    public Quote saveQuote(Quote quote) {
        double finalPremium = quote.getBasePremium();

        if (quote.getClientAge() < 30) {
            finalPremium -= finalPremium * 0.10;
        }

        if (quote.getCoverageAmount() > 500000) {
            finalPremium += finalPremium * 0.05;
        }

        quote.setFinalPremium(finalPremium);

        return quoteRepository.save(quote);
    }

    public Quote quoteById(Long id) {
        return quoteRepository.findById(id).orElse(null);
    }
}
