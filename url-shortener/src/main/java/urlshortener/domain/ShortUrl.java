package urlshortener.domain;

import jakarta.persistence.*;

/**
 * Entity (DB 테이블과 매핑)
 */
@Entity
public class ShortUrl {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String shortKey;

    @Column(length = 2048)
    private String longUrl;

    public ShortUrl() {}

    public ShortUrl(String shortKey, String longUrl) {
        this.shortKey = shortKey;
        this.longUrl = longUrl;
    }

    public String getShortKey() {
        return shortKey;
    }

    public String getLongUrl() {
        return longUrl;
    }
}