package urlshortener.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import urlshortener.service.ShortUrlService;

@RestController
public class ShortUrlController {

    private final ShortUrlService service;

    public ShortUrlController(ShortUrlService service) {
        this.service = service;
    }

    // 1. URL 생성
    @PostMapping("/shorten")
    public String shorten(@RequestParam String longUrl) {

        String shortKey = service.createShortUrl(longUrl);

        return "http://localhost:8080/" + shortKey;
    }

    // 2. 리다이렉트 (핵심)
    @GetMapping("/{shortKey}")
    public ResponseEntity<?> redirect(@PathVariable String shortKey) {

        String longUrl = service.getLongUrl(shortKey);

        return ResponseEntity
                .status(302)
                .location(URI.create(longUrl))
                .build();
    }
}