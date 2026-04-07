package demo.com.example.demo.api.dto;

import java.util.List;

public record NewsResearchResponse(
    List<ArticleCardResponse> researchArticles,
    List<ArticleCardResponse> interviews,
    List<ArticleCardResponse> festivalNews,
    List<MediaItemResponse> academicMaterials
) {
}
