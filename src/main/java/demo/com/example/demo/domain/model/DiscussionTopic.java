package demo.com.example.demo.domain.model;

import java.util.List;

public record DiscussionTopic(
    String slug,
    String title,
    String type,
    String summary,
    int comments,
    List<String> tags,
    String lastActivityAt
) {
}
