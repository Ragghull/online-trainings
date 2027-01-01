package com.dao.impl;

import com.dao.TeamOwnerDao;
import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.exception.InvalidInputException;
import com.repository.TeamOwnerRepository;

import java.util.List;

// Checks the input before it goes to the database
public class TeamOwnerDaoImpl implements TeamOwnerDao {

    TeamOwnerRepository teamOwnerRepository = new TeamOwnerRepository();

    @Override
    public List<AlertDto> getMyAlerts(String username) {
        return teamOwnerRepository.getMyAlerts(username);
    }

    @Override
    public List<RecommendationDto> getMyRecommendations(String username) {
        return teamOwnerRepository.getMyRecommendations(username);
    }

    // Only DONE or IGNORED is allowed
    @Override
    public boolean updateRecommendation(String username, long id, String status)
    {
        if (!List.of("DONE", "IGNORED").contains(status)) {
            throw new InvalidInputException(" Status must be DONE or IGNORED");
        }

        return teamOwnerRepository.updateRecommendation(username,id,status);
    }
}
