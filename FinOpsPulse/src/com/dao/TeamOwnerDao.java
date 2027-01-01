package com.dao;

import com.dto.AlertDto;
import com.dto.RecommendationDto;

import java.util.List;

// Interface = only the method names for the team owner menu. The code is in TeamOwnerDaoImpl
public interface TeamOwnerDao {

    List<AlertDto> getMyAlerts(String username);

    List<RecommendationDto> getMyRecommendations(String username);

    boolean updateRecommendation(String username, long id, String status);
}
