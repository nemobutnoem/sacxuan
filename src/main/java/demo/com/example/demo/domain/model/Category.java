package demo.com.example.demo.domain.model;

public record Category(
    String slug,
    String name,
    String description,
    String coverImage
) {
}
