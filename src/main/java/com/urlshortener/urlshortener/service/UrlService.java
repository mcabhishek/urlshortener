package com.urlshortener.urlshortener.service;

import com.urlshortener.urlshortener.model.Url;
import com.urlshortener.urlshortener.repository.UrlRepository;
import com.urlshortener.urlshortener.util.Base62Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    // ✅ CREATE SHORT URL (CUSTOM + AUTO)
    public String shortenUrl(String longUrl, String customCode) {

        // 🔥 CUSTOM URL LOGIC
        if (customCode != null && !customCode.isEmpty()) {

            if (repository.findByShortCode(customCode).isPresent()) {
                throw new RuntimeException("Custom URL already taken");
            }

            Url url = new Url();
            url.setLongUrl(longUrl);
            url.setShortCode(customCode);

            repository.save(url);

            return customCode;
        }

        // 🔥 AUTO GENERATED
        Url url = new Url();
        url.setLongUrl(longUrl);

        Url saved = repository.save(url);

        String shortCode = Base62Util.encode(saved.getId());
        saved.setShortCode(shortCode);

        repository.save(saved);

        return shortCode;
    }

    // ✅ GET ORIGINAL URL
    public String getLongUrl(String shortCode) {

        return repository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"))
                .getLongUrl();
    }
}