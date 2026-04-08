package com.urlshortener.urlshortener.validation;

import com.urlshortener.urlshortener.exception.InvalidUrlException;

import java.net.MalformedURLException;
import java.net.URL;

public class UrlValidator {

    public static void validate(String url) {

        if (url == null || url.trim().isEmpty()) {
            throw new InvalidUrlException("URL cannot be empty");
        }

        try {
            new URL(url); // checks valid format
        } catch (MalformedURLException e) {
            throw new InvalidUrlException("Invalid URL format");
        }

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            throw new InvalidUrlException("URL must start with http:// or https://");
        }
    }
}
// http://localhost:8080/shorten?url=https://github.com/mcabhishek&custom=g