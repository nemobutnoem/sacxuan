package demo.com.example.demo.domain.model;

import java.util.List;

public record MediaItem(
    String id,
    String type,
    String title,
    String source,
    String thumbnailUrl,
    List<String> tags
) {
}
