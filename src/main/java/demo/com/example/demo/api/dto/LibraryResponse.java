package demo.com.example.demo.api.dto;

import java.util.List;

public record LibraryResponse(
    List<MediaItemResponse> images,
    List<MediaItemResponse> videos
) {
}
