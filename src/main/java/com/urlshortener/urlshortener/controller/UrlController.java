package com.urlshortener.urlshortener.controller;

import com.urlshortener.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    @Autowired
    private UrlService service;

    // Home
    @GetMapping("/")
    public String home() {
        return "URL Shortener Running!";
    }

    // ✅ CREATE SHORT URL (WITH CUSTOM SUPPORT)
    @GetMapping("/shorten")
    public String shorten(
            @RequestParam String url,
            @RequestParam(required = false) String custom) {

        return service.shortenUrl(url, custom);
    }

    // ✅ REDIRECT
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {

        String longUrl = service.getLongUrl(shortCode);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
}