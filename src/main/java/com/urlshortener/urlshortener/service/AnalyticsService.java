package com.urlshortener.urlshortener.service;

import com.urlshortener.urlshortener.model.Url;
import com.urlshortener.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsService {

    private final UrlRepository repo;

    public AnalyticsService(UrlRepository repo) {
        this.repo = repo;
    }

    public void increment(String code) {
        Url url = repo.findByShortCode(code)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        url.setClickCount(url.getClickCount() + 1);
        repo.save(url);
    }

    public long getClicks(String code) {
        return repo.findByShortCode(code)
                .orElseThrow(() -> new RuntimeException("URL not found"))
                .getClickCount();
    }
}