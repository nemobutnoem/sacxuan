package demo.com.example.demo.api.dto;

import java.util.List;

public record ArticleDetailResponse(
    String slug,
    String title,
    String excerpt,
    String category,
    List<String> tags,
    String coverImage,
    String publishedAt,
    AuthorResponse author,
    List<String> content,
    List<ArticleCardResponse> relatedArticles
) {
}
