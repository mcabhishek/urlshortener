package com.urlshortener.urlshortener.dto;

public class UrlResponse {

    private String shortCode;
    private String message;

    public UrlResponse(String shortCode, String message) {
        this.shortCode = shortCode;
        this.message = message;
    }

    public String getShortCode() { return shortCode; }
    public String getMessage() { return message; }
}