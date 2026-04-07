package demo.com.example.demo.domain.model;

import java.util.List;

public record Article(
    String slug,
    String title,
    String excerpt,
    String category,
    List<String> tags,
    String coverImage,
    String publishedAt,
    Author author,
    List<String> content,
    boolean featured,
    boolean beginnerGuide,
    String collection
) {
}
