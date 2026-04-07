package demo.com.example.demo.domain.model;

import java.util.List;

public record SiteProfile(
    String siteTitle,
    String subtitle,
    String owner,
    String vision,
    String mission,
    List<String> focusAreas,
    List<CommunityRule> communityRules
) {
}
