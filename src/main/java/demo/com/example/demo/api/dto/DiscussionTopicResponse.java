package demo.com.example.demo.api.dto;

import java.util.List;

public record DiscussionTopicResponse(
    String slug,
    String title,
    String type,
    String summary,
    int comments,
    List<String> tags,
    String lastActivityAt
) {
}
