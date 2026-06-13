package com.example.urlshortener.controller;

import com.example.urlshortener.dto.CreateUrlRequest;
import com.example.urlshortener.dto.CreateUrlResponse;
import com.example.urlshortener.entity.UrlMapping;
import com.example.urlshortener.service.UrlService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    @PostMapping("/api/urls")
    public ResponseEntity<CreateUrlResponse> createUrl(
            @Valid @RequestBody CreateUrlRequest request,
            HttpServletRequest httpRequest) {

        UrlMapping mapping =
                service.createShortUrl(request.getUrl());

        String shortUrl =
                httpRequest.getScheme()
                        + "://"
                        + httpRequest.getServerName()
                        + ":"
                        + httpRequest.getServerPort()
                        + "/"
                        + mapping.getShortCode();

        return ResponseEntity.ok(
                new CreateUrlResponse(
                        mapping.getShortCode(),
                        shortUrl
                )
        );
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(
            @PathVariable String shortCode) {

        UrlMapping mapping =
                service.findByShortCode(shortCode);

        return ResponseEntity
                .status(302)
                .header(
                        HttpHeaders.LOCATION,
                        mapping.getOriginalUrl()
                )
                .build();
    }
}