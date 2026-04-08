package com.urlshortener.urlshortener.dto;

public class UrlRequest {

    private String url;
    private int expiry;

    public String getUrl() { return url; }
    public int getExpiry() { return expiry; }
}