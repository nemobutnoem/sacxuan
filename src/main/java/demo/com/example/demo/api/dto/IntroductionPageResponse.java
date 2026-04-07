package demo.com.example.demo.api.dto;

import java.util.List;

public record IntroductionPageResponse(
    String heroTitle,
    String visionTitle,
    String visionDescription,
    String principlesTitle,
    List<String> principles,
    String footerTitle,
    List<NavigationItemResponse> footerLinks
) {
}
