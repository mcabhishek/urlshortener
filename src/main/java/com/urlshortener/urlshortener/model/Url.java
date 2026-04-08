package com.urlshortener.urlshortener.model;

import jakarta.persistence.*;

@Entity
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String longUrl;

    @Column(unique = true)
    private String shortCode;

    // ✅ ADD THIS
    private int clickCount = 0;

    // getters & setters

    public Long getId() { return id; }

    public String getLongUrl() { return longUrl; }

    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }

    public String getShortCode() { return shortCode; }

    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    // ✅ NEW METHODS
    public int getClickCount() { return clickCount; }

    public void setClickCount(int clickCount) { this.clickCount = clickCount; }
}