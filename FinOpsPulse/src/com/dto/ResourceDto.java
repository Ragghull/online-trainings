package com.dto;

// One resource line on the screen
// Record = a short class that only holds data
public record ResourceDto(

        int id,
        String resource_name,
        String resource_type,
        String account_name,
        String team_name
) {


}
