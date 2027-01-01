package com.dto;

import java.time.LocalDate;
import java.util.Date;

// One alert line on the screen
// Record = a short class that only holds data
public record AlertDto(
        String team_name,
        String message,
        LocalDate alertDate
) {
}
