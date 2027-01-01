package com.dto;

// A team and its total cost
// Record = a short class that only holds data
public record TeamCostDto(

        String team_name,
        double total_cost
)
{
}
