package demo.com.example.demo.service;

import demo.com.example.demo.api.dto.ApiInfoResponse;
import demo.com.example.demo.api.dto.ArticleCardResponse;
import demo.com.example.demo.api.dto.ArticleDetailResponse;
import demo.com.example.demo.api.dto.AuthorResponse;
import demo.com.example.demo.api.dto.CategoryResponse;
import demo.com.example.demo.api.dto.CommunityRuleResponse;
import demo.com.example.demo.api.dto.DiscussionTopicResponse;
import demo.com.example.demo.api.dto.HomeResponse;
import demo.com.example.demo.api.dto.IntroductionPageResponse;
import demo.com.example.demo.api.dto.LandingPageResponse;
import demo.com.example.demo.api.dto.LibraryResponse;
import demo.com.example.demo.api.dto.MediaItemResponse;
import demo.com.example.demo.api.dto.MemberProfileResponse;
import demo.com.example.demo.api.dto.NavigationItemResponse;
import demo.com.example.demo.api.dto.NewsResearchResponse;
import demo.com.example.demo.api.dto.TempleCardResponse;
import demo.com.example.demo.api.dto.TempleDetailResponse;
import demo.com.example.demo.domain.model.Article;
import demo.com.example.demo.domain.model.Author;
import demo.com.example.demo.domain.model.Category;
import demo.com.example.demo.domain.model.CommunityRule;
import demo.com.example.demo.domain.model.DiscussionTopic;
import demo.com.example.demo.domain.model.MediaItem;
import demo.com.example.demo.domain.model.MemberProfile;
import demo.com.example.demo.domain.model.Temple;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SiteContentService {

    private final ContentRepository repository;

    public SiteContentService(ContentRepository repository) {
        this.repository = repository;
    }

    public HomeResponse getHome() {
        return new HomeResponse(
            repository.getSiteProfile().siteTitle(),
            repository.getSiteProfile().subtitle(),
            "Di san van hoa tam linh",
            "Noi hoi tu tri thuc, niem tin va ve dep ruc ro cua tin nguong tho Mau Tam phu.",
            "https://images.unsplash.com/photo-1524492412937-b28074a5d7da",
            repository.getArticles().stream().filter(Article::featured).limit(5).map(this::toArticleCard).toList(),
            repository.getArticles().stream().limit(5).map(this::toArticleCard).toList(),
            repository.getArticles().stream().filter(Article::beginnerGuide).limit(5).map(this::toArticleCard).toList(),
            repository.getTemples().stream().limit(3).map(this::toTempleCard).toList(),
            repository.getDiscussions().stream().limit(4).map(this::toDiscussionTopic).toList(),
            repository.getMediaItems().stream().limit(4).map(this::toMediaItem).toList()
        );
    }

    public LandingPageResponse getLandingPage() {
        return new LandingPageResponse(
            "Sac Xuan Cua Mau",
            List.of(
                new NavigationItemResponse("Introduction", "/introduction.html"),
                new NavigationItemResponse("Knowledge", "#knowledge"),
                new NavigationItemResponse("Temples and Palaces", "#temples"),
                new NavigationItemResponse("Culture & Arts", "#culture-arts"),
                new NavigationItemResponse("Community", "#community"),
                new NavigationItemResponse("Library", "#library")
            ),
            "DI SAN VAN HOA TAM LINH",
            "The Radiance of Spring at the Mother Goddess's Gate",
            "Noi hoi tu tri thuc, niem tin va ve dep ruc ro cua tin nguong tho Mau Tam phu - Di san van hoa phi vat the nhan loai.",
            "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?auto=format&fit=crop&w=2000&q=80",
            "/media/hero-fire.mp4",
            "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?auto=format&fit=crop&w=2000&q=80"
        );
    }

    public IntroductionPageResponse getIntroductionPage() {
        return new IntroductionPageResponse(
            "INTRODUCTION",
            "VISION",
            "To become the leading digital sanctuary for preserving and radiating Vietnam's spiritual heritage, where traditional values are honored through a modern, scholarly lens. We aim to redefine the expression of faith as a cultural treasury that helps modern individuals find clarity and restore internal balance.",
            "PRINCIPLES",
            List.of(
                "Respect the heritage and represent sacred practices with dignity.",
                "Promote cultural understanding instead of superstition and fear.",
                "Ground every learning path in trusted sources and lived traditions."
            ),
            "Sac xuan cua mau",
            List.of(
                new NavigationItemResponse("Foundation guide", "#"),
                new NavigationItemResponse("Knowledge archive", "#"),
                new NavigationItemResponse("Community forum", "#")
            )
        );
    }

    public List<CategoryResponse> getCategories() {
        return repository.getCategories().stream().map(this::toCategory).toList();
    }

    public List<ArticleCardResponse> getArticles(String category, String tag, Boolean featured) {
        return repository.getArticles().stream()
            .filter(article -> category == null || article.category().equalsIgnoreCase(category))
            .filter(article -> tag == null || article.tags().stream().anyMatch(existing -> existing.equalsIgnoreCase(tag)))
            .filter(article -> featured == null || article.featured() == featured)
            .map(this::toArticleCard)
            .toList();
    }

    public ArticleDetailResponse getArticleBySlug(String slug) {
        Article article = repository.getArticles().stream()
            .filter(existing -> existing.slug().equalsIgnoreCase(slug))
            .findFirst()
            .orElseThrow(() -> notFound("Article not found"));

        List<ArticleCardResponse> relatedArticles = repository.getArticles().stream()
            .filter(existing -> !existing.slug().equals(article.slug()))
            .filter(existing -> existing.category().equalsIgnoreCase(article.category())
                || existing.tags().stream().anyMatch(article.tags()::contains))
            .limit(3)
            .map(this::toArticleCard)
            .toList();

        return new ArticleDetailResponse(
            article.slug(),
            article.title(),
            article.excerpt(),
            article.category(),
            article.tags(),
            article.coverImage(),
            article.publishedAt(),
            toAuthor(article.author()),
            article.content(),
            relatedArticles
        );
    }

    public List<TempleCardResponse> getTemples() {
        return repository.getTemples().stream().map(this::toTempleCard).toList();
    }

    public TempleDetailResponse getTempleBySlug(String slug) {
        Temple temple = repository.getTemples().stream()
            .filter(existing -> existing.slug().equalsIgnoreCase(slug))
            .findFirst()
            .orElseThrow(() -> notFound("Temple not found"));

        return new TempleDetailResponse(
            temple.slug(),
            temple.name(),
            temple.location(),
            temple.history(),
            temple.deity(),
            temple.mainFestival(),
            temple.travelTips(),
            temple.coverImage(),
            temple.tags()
        );
    }

    public List<DiscussionTopicResponse> getDiscussions() {
        return repository.getDiscussions().stream()
            .sorted(Comparator.comparing(DiscussionTopic::lastActivityAt).reversed())
            .map(this::toDiscussionTopic)
            .toList();
    }

    public LibraryResponse getLibrary() {
        List<MediaItemResponse> images = repository.getMediaItems().stream()
            .filter(item -> item.type().equalsIgnoreCase("image"))
            .map(this::toMediaItem)
            .toList();
        List<MediaItemResponse> videos = repository.getMediaItems().stream()
            .filter(item -> item.type().equalsIgnoreCase("video"))
            .map(this::toMediaItem)
            .toList();
        return new LibraryResponse(images, videos);
    }

    public NewsResearchResponse getNewsResearch() {
        List<ArticleCardResponse> research = repository.getArticles().stream()
            .filter(article -> article.collection().equals("research"))
            .map(this::toArticleCard)
            .toList();
        List<ArticleCardResponse> interviews = repository.getArticles().stream()
            .filter(article -> article.collection().equals("interview"))
            .map(this::toArticleCard)
            .toList();
        List<ArticleCardResponse> templeNews = repository.getArticles().stream()
            .filter(article -> article.category().equalsIgnoreCase("Temples & Palaces"))
            .map(this::toArticleCard)
            .toList();
        List<MediaItemResponse> academicMaterials = repository.getMediaItems().stream()
            .filter(item -> item.tags().stream().anyMatch(tag -> tag.equalsIgnoreCase("#HocThuat")))
            .map(this::toMediaItem)
            .toList();
        return new NewsResearchResponse(research, interviews, templeNews, academicMaterials);
    }

    public List<MemberProfileResponse> getMembers() {
        return repository.getMembers().stream().map(this::toMemberProfile).toList();
    }

    public ApiInfoResponse getApiInfo() {
        return new ApiInfoResponse("Tin Nguong Tho Mau API is running.");
    }

    private ResponseStatusException notFound(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }

    private ArticleCardResponse toArticleCard(Article article) {
        return new ArticleCardResponse(
            article.slug(),
            article.title(),
            article.excerpt(),
            article.category(),
            article.tags(),
            article.coverImage(),
            article.publishedAt(),
            toAuthor(article.author()),
            article.featured()
        );
    }

    private TempleCardResponse toTempleCard(Temple temple) {
        return new TempleCardResponse(
            temple.slug(),
            temple.name(),
            temple.location(),
            temple.shortDescription(),
            temple.mainFestival(),
            temple.coverImage()
        );
    }

    private DiscussionTopicResponse toDiscussionTopic(DiscussionTopic topic) {
        return new DiscussionTopicResponse(
            topic.slug(),
            topic.title(),
            topic.type(),
            topic.summary(),
            topic.comments(),
            topic.tags(),
            topic.lastActivityAt()
        );
    }

    private MediaItemResponse toMediaItem(MediaItem item) {
        return new MediaItemResponse(
            item.id(),
            item.type().toLowerCase(Locale.ROOT),
            item.title(),
            item.source(),
            item.thumbnailUrl(),
            item.tags()
        );
    }

    private MemberProfileResponse toMemberProfile(MemberProfile member) {
        return new MemberProfileResponse(
            member.id(),
            member.displayName(),
            member.role(),
            member.bio(),
            member.interests()
        );
    }

    private CategoryResponse toCategory(Category category) {
        return new CategoryResponse(
            category.slug(),
            category.name(),
            category.description(),
            category.coverImage()
        );
    }

    private CommunityRuleResponse toCommunityRule(CommunityRule rule) {
        return new CommunityRuleResponse(rule.title(), rule.description());
    }

    private AuthorResponse toAuthor(Author author) {
        return new AuthorResponse(author.name(), author.role(), author.avatarUrl());
    }
}
