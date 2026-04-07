package demo.com.example.demo.api.dto;

import java.util.List;

public record MediaItemResponse(
    String id,
    String type,
    String title,
    String source,
    String thumbnailUrl,
    List<String> tags
) {
}
