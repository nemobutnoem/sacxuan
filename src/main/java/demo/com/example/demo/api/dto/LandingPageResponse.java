package demo.com.example.demo.api.dto;

import java.util.List;

public record LandingPageResponse(
    String siteName,
    List<NavigationItemResponse> navigation,
    String sectionLabel,
    String heroTitle,
    String heroDescription,
    String heroBackgroundUrl,
    String heroVideoUrl,
    String heroVideoPosterUrl
) {
}
