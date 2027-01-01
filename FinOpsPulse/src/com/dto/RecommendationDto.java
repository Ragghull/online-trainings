package com.dto;

// One recommendation line on the screen
// Record = a short class that only holds data
public record RecommendationDto(
        int id,
        String resource_name,
        String team_name,
        String reason,
        String status
) {
}
