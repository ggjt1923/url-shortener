package com.example.urlshortener.service;

import com.example.urlshortener.entity.UrlMapping;
import com.example.urlshortener.exception.UrlNotFoundException;
import com.example.urlshortener.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.UUID;

@Service
public class UrlService {

    private final UrlMappingRepository repository;

    public UrlService(UrlMappingRepository repository) {
        this.repository = repository;
    }

    public UrlMapping createShortUrl(String originalUrl) {

        String processedUrl = normalizeUrl(originalUrl);
        validateUrl(processedUrl);

        String shortCode = generateUniqueShortCode();

        UrlMapping mapping =
                new UrlMapping(shortCode, originalUrl);

        return repository.save(mapping);
    }

    public UrlMapping findByShortCode(String shortCode) {
        return repository.findByShortCode(shortCode)
                .orElseThrow(() ->
                        new UrlNotFoundException(shortCode));
    }

    private String generateUniqueShortCode() {

        String shortCode;

        do {
            shortCode = UUID.randomUUID()
                    .toString()
                    .replace("-", "")
                    .substring(0, 6);
        } while(repository.findByShortCode(shortCode).isPresent());

        return shortCode;
    }

    private void validateUrl(String url) {
        try {
            URI uri = URI.create(url);

            if (uri.getScheme() == null ||
                    uri.getHost() == null) {
                throw new IllegalArgumentException("Invalid URL");
            }

        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid URL");
        }
    }

    public String normalizeUrl(String url) {
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return "https://" + url;
        }
        return url;
    }
}