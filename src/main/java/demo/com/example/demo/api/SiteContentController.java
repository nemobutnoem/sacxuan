package demo.com.example.demo.api;

import demo.com.example.demo.api.dto.ApiInfoResponse;
import demo.com.example.demo.api.dto.ArticleCardResponse;
import demo.com.example.demo.api.dto.ArticleDetailResponse;
import demo.com.example.demo.api.dto.CategoryResponse;
import demo.com.example.demo.api.dto.DiscussionTopicResponse;
import demo.com.example.demo.api.dto.HomeResponse;
import demo.com.example.demo.api.dto.IntroductionPageResponse;
import demo.com.example.demo.api.dto.LandingPageResponse;
import demo.com.example.demo.api.dto.LibraryResponse;
import demo.com.example.demo.api.dto.MemberProfileResponse;
import demo.com.example.demo.api.dto.NewsResearchResponse;
import demo.com.example.demo.api.dto.TempleCardResponse;
import demo.com.example.demo.api.dto.TempleDetailResponse;
import demo.com.example.demo.service.SiteContentService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SiteContentController {

    private final SiteContentService service;

    public SiteContentController(SiteContentService service) {
        this.service = service;
    }

    @GetMapping
    public ApiInfoResponse apiInfo() {
        return service.getApiInfo();
    }

    @GetMapping("/landing")
    public LandingPageResponse getLandingPage() {
        return service.getLandingPage();
    }

    @GetMapping("/introduction")
    public IntroductionPageResponse getIntroductionPage() {
        return service.getIntroductionPage();
    }

    @GetMapping("/home")
    public HomeResponse getHome() {
        return service.getHome();
    }

    @GetMapping("/categories")
    public List<CategoryResponse> getCategories() {
        return service.getCategories();
    }

    @GetMapping("/articles")
    public List<ArticleCardResponse> getArticles(
        @RequestParam(required = false) String category,
        @RequestParam(required = false) String tag,
        @RequestParam(required = false) Boolean featured
    ) {
        return service.getArticles(category, tag, featured);
    }

    @GetMapping("/articles/{slug}")
    public ArticleDetailResponse getArticleBySlug(@PathVariable String slug) {
        return service.getArticleBySlug(slug);
    }

    @GetMapping("/temples")
    public List<TempleCardResponse> getTemples() {
        return service.getTemples();
    }

    @GetMapping("/temples/{slug}")
    public TempleDetailResponse getTempleBySlug(@PathVariable String slug) {
        return service.getTempleBySlug(slug);
    }

    @GetMapping("/discussions")
    public List<DiscussionTopicResponse> getDiscussions() {
        return service.getDiscussions();
    }

    @GetMapping("/library")
    public LibraryResponse getLibrary() {
        return service.getLibrary();
    }

    @GetMapping("/news-research")
    public NewsResearchResponse getNewsResearch() {
        return service.getNewsResearch();
    }

    @GetMapping("/members")
    public List<MemberProfileResponse> getMembers() {
        return service.getMembers();
    }
}
