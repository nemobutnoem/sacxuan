package demo.com.example.demo.domain.model;

import java.util.List;

public record Temple(
    String slug,
    String name,
    String location,
    String shortDescription,
    String history,
    String deity,
    String mainFestival,
    List<String> travelTips,
    String coverImage,
    List<String> tags
) {
}
