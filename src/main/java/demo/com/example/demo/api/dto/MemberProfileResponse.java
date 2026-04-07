package demo.com.example.demo.api.dto;

import java.util.List;

public record MemberProfileResponse(
    String id,
    String displayName,
    String role,
    String bio,
    List<String> interests
) {
}
