package demo.com.example.demo.api.dto;

public record TempleCardResponse(
    String slug,
    String name,
    String location,
    String shortDescription,
    String mainFestival,
    String coverImage
) {
}
