package demo.com.example.demo.service;

import demo.com.example.demo.domain.model.Article;
import demo.com.example.demo.domain.model.Author;
import demo.com.example.demo.domain.model.Category;
import demo.com.example.demo.domain.model.CommunityRule;
import demo.com.example.demo.domain.model.DiscussionTopic;
import demo.com.example.demo.domain.model.MediaItem;
import demo.com.example.demo.domain.model.MemberProfile;
import demo.com.example.demo.domain.model.SiteProfile;
import demo.com.example.demo.domain.model.Temple;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ContentRepository {

    private final SiteProfile siteProfile = new SiteProfile(
        "Sac Xuan Cua Mau",
        "A digital project preserving and sharing Mother Goddess heritage.",
        "Editorial Team",
        "Build a respectful learning space around living spiritual heritage.",
        "Connect trustworthy knowledge, visual archives, and healthy community dialogue.",
        List.of(
            "Beginner-friendly cultural explanations.",
            "Temple and ritual context with verified references.",
            "Community-first discussion without superstition content."
        ),
        List.of(
            new CommunityRule("Respect heritage", "No mocking sacred practice or harmful speech."),
            new CommunityRule("No superstition bait", "No fear-based claims, fortune-selling, or manipulation."),
            new CommunityRule("Use reliable sources", "Prioritize documented research and lived cultural context.")
        )
    );

    private final List<Category> categories = List.of(
        new Category("introduction", "Introduction", "Project vision and community direction.", "https://images.unsplash.com/photo-1518998053901-5348d3961a04"),
        new Category("knowledge", "Knowledge", "Beginner guide to belief systems and ritual context.", "https://images.unsplash.com/photo-1516321318423-f06f85e504b3"),
        new Category("temples", "Temples & Palaces", "Important temple locations and cultural routes.", "https://images.unsplash.com/photo-1524492412937-b28074a5d7da"),
        new Category("culture", "Culture & Arts", "Music, costumes, and symbolic performance.", "https://images.unsplash.com/photo-1503095396549-807759245b35"),
        new Category("community", "Community", "Thoughtful discussion and Q&A.", "https://images.unsplash.com/photo-1529156069898-49953e39b3ac"),
        new Category("library", "Library", "Visual and multimedia archive.", "https://images.unsplash.com/photo-1492691527719-9d1e07e534b4")
    );

    private final Author founder = new Author("Project Editorial Team", "Curator", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e");
    private final Author researcher = new Author("Cultural Research Contributor", "Research", "https://images.unsplash.com/photo-1494790108377-be9c29b29330");

    private final List<Article> articles = List.of(
        new Article(
            "what-is-mother-goddess-belief",
            "What is Mother Goddess belief and why is it a living heritage?",
            "A concise introduction for readers who want context before ritual details.",
            "Knowledge",
            List.of("#Beginner", "#History"),
            "https://images.unsplash.com/photo-1522202176988-66273c2fd55f",
            "2026-03-19",
            founder,
            List.of(
                "Mother Goddess belief is best understood as a cultural system tied to memory, art, and community.",
                "A respectful approach avoids sensational framing and keeps historical context central."
            ),
            true,
            true,
            "research"
        ),
        new Article(
            "four-palaces-beginner-map",
            "A beginner map to the Four Palaces system",
            "How newcomers can read names, symbols, and roles without confusion.",
            "Knowledge",
            List.of("#Beginner", "#System"),
            "https://images.unsplash.com/photo-1516570161787-2fd917215a3d",
            "2026-03-18",
            researcher,
            List.of("Start with structure first, then move to detailed figures and narratives."),
            true,
            true,
            "research"
        ),
        new Article(
            "hau-dong-cultural-reading",
            "Reading Hau Dong through culture and performance",
            "A culture-first lens on music, costume, and staged ritual expression.",
            "Culture & Arts",
            List.of("#Performance", "#Culture"),
            "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee",
            "2026-03-17",
            founder,
            List.of("Ritual performance should be interpreted with context, not spectacle alone."),
            true,
            false,
            "featured"
        ),
        new Article(
            "phu-day-cultural-memory",
            "Phu Day in northern cultural memory",
            "Historical notes and practical travel etiquette for first-time visitors.",
            "Temples & Palaces",
            List.of("#Temple", "#Travel"),
            "https://images.unsplash.com/photo-1467269204594-9661b134dd2b",
            "2026-03-16",
            researcher,
            List.of("Temple pages should combine history, behavior guidance, and logistics."),
            false,
            false,
            "featured"
        ),
        new Article(
            "unesco-community-contribution",
            "Community contribution behind UNESCO recognition",
            "How artisans, practitioners, and researchers built a shared documentation effort.",
            "News & Research",
            List.of("#UNESCO", "#Community"),
            "https://images.unsplash.com/photo-1517048676732-d65bc937f952",
            "2026-03-14",
            researcher,
            List.of("Heritage recognition is collective labor, not a single-person narrative."),
            true,
            false,
            "research"
        )
    );

    private final List<Temple> temples = List.of(
        new Temple(
            "phu-day",
            "Phu Day",
            "Nam Dinh, Vietnam",
            "A core temple complex connected to spring festival routes.",
            "A major node in Mother Goddess pilgrimage memory.",
            "Lieu Hanh Holy Mother",
            "Phu Day Festival",
            List.of("Dress respectfully.", "Follow local guidance in crowded hours."),
            "https://images.unsplash.com/photo-1493558103817-58b2924bce98",
            List.of("#PhuDay", "#Festival")
        ),
        new Temple(
            "den-song",
            "Den Song",
            "Thanh Hoa, Vietnam",
            "A well-known destination in northern-central pilgrimage circuits.",
            "Known for ritual continuity and local oral narratives.",
            "Lieu Hanh Holy Mother",
            "Den Song Festival",
            List.of("Check local schedule before visiting."),
            "https://images.unsplash.com/photo-1500534623283-312aade485b7",
            List.of("#DenSong", "#Temple")
        ),
        new Temple(
            "den-bao-ha",
            "Den Bao Ha",
            "Lao Cai, Vietnam",
            "A cultural destination in the northwest heritage route.",
            "Combines local historical memory and ritual practice.",
            "Ong Hoang Bay",
            "Den Bao Ha Festival",
            List.of("Respect both local life and site regulations."),
            "https://images.unsplash.com/photo-1506744038136-46273834b3fb",
            List.of("#BaoHa", "#Northwest")
        )
    );

    private final List<DiscussionTopic> discussions = List.of(
        new DiscussionTopic(
            "where-to-start",
            "Where should beginners start learning?",
            "Q&A",
            "Collecting reliable starter resources and common pitfalls.",
            18,
            List.of("#Beginner", "#Guide"),
            "2026-03-19T09:00:00"
        ),
        new DiscussionTopic(
            "heritage-vs-commercialization",
            "How to distinguish heritage preservation from commercialization?",
            "Academic Discussion",
            "A practical framework for evaluating media and events.",
            26,
            List.of("#Heritage", "#Community"),
            "2026-03-19T08:15:00"
        ),
        new DiscussionTopic(
            "phu-day-first-trip",
            "First trip to Phu Day: what to prepare?",
            "Experience Sharing",
            "Travel, etiquette, and observation tips for first-time visitors.",
            11,
            List.of("#PhuDay", "#Festival"),
            "2026-03-18T21:30:00"
        )
    );

    private final List<MediaItem> mediaItems = List.of(
        new MediaItem("video-01", "video", "Beginner visual guide", "https://www.youtube.com/watch?v=sample1", "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f", List.of("#Beginner")),
        new MediaItem("video-02", "video", "Annotated ritual excerpt", "https://www.youtube.com/watch?v=sample2", "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee", List.of("#Ritual")),
        new MediaItem("image-01", "image", "Phu Day seasonal scene", "internal://gallery/phu-day-01", "https://images.unsplash.com/photo-1493558103817-58b2924bce98", List.of("#Temple")),
        new MediaItem("image-02", "image", "Costume archive still", "internal://gallery/costume-01", "https://images.unsplash.com/photo-1503095396549-807759245b35", List.of("#Costume"))
    );

    private final List<MemberProfile> members = List.of(
        new MemberProfile("member-01", "Nguyen Minh", "Moderator", "Curates beginner resources and discussion summaries.", List.of("Ritual", "History")),
        new MemberProfile("member-02", "Linh Tran", "Research Member", "Focuses on temple field notes and archive indexing.", List.of("Temples", "UNESCO")),
        new MemberProfile("member-03", "Alex Nguyen", "International Contributor", "Supports bilingual interpretation for global readers.", List.of("Bilingual content", "Heritage education"))
    );

    public SiteProfile getSiteProfile() {
        return siteProfile;
    }

    public List<Category> getCategories() {
        return categories;
    }

    public List<Article> getArticles() {
        return articles;
    }

    public List<Temple> getTemples() {
        return temples;
    }

    public List<DiscussionTopic> getDiscussions() {
        return discussions;
    }

    public List<MediaItem> getMediaItems() {
        return mediaItems;
    }

    public List<MemberProfile> getMembers() {
        return members;
    }
}