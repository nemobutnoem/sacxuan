package demo.com.example.demo.api.dto;

import java.util.List;

public record HomeResponse(
    String title,
    String subtitle,
    String heroTitle,
    String heroTagline,
    String heroMediaUrl,
    List<ArticleCardResponse> featuredArticles,
    List<ArticleCardResponse> latestArticles,
    List<ArticleCardResponse> beginnerGuides,
    List<TempleCardResponse> featuredTemples,
    List<DiscussionTopicResponse> latestDiscussions,
    List<MediaItemResponse> featuredMedia
) {
}
