package demo.com.example.demo.api.dto;

import java.util.List;

public record TempleDetailResponse(
    String slug,
    String name,
    String location,
    String history,
    String deity,
    String mainFestival,
    List<String> travelTips,
    String coverImage,
    List<String> tags
) {
}
