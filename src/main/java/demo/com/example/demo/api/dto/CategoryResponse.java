package demo.com.example.demo.api.dto;

public record CategoryResponse(
    String slug,
    String name,
    String description,
    String coverImage
) {
}
