package demo.com.example.demo.domain.model;

import java.util.List;

public record MemberProfile(
    String id,
    String displayName,
    String role,
    String bio,
    List<String> interests
) {
}
