package urlshortener.service;

import java.util.Optional;
import java.util.Random;

import org.springframework.stereotype.Service;

import urlshortener.domain.ShortUrl;
import urlshortener.repository.ShortUrlRepository;

@Service
public class ShortUrlService {

    private final ShortUrlRepository repository;

    private static final String BASE62 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int KEY_LENGTH = 6;

    public ShortUrlService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    // URL 생성
    public String createShortUrl(String longUrl) {

        // 이미 존재하면 재사용
        Optional<ShortUrl> existing = repository.findByLongUrl(longUrl);
        if (existing.isPresent()) {
            return existing.get().getShortKey();
        }

        String shortKey = generateKey();

        ShortUrl shortUrl = new ShortUrl(shortKey, longUrl);
        repository.save(shortUrl);

        return shortKey;
    }

    // 조회
    public String getLongUrl(String shortKey) {
        return repository.findByShortKey(shortKey)
                .orElseThrow(() -> new RuntimeException("URL not found"))
                .getLongUrl();
    }

    // 랜덤 키 생성
    private String generateKey() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < KEY_LENGTH; i++) {
            sb.append(BASE62.charAt(random.nextInt(BASE62.length())));
        }

        return sb.toString();
    }
}