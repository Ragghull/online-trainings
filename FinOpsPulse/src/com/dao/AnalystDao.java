package com.dao;


import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.dto.ResourceDto;
import com.dto.TeamCostDto;
import com.model.Budget;
import com.model.CloudAccount;
import com.model.CostRecord;
import com.model.Resource;

import java.util.List;

// Interface = only the method names for the analyst menu. The code is in AnalystDaoImpl
public interface AnalystDao {

    boolean addCloudAccount(CloudAccount account);

    List<ResourceDto> getAllResources();

    boolean addResources(Resource resource);

    boolean tagResources(long resource_id,long team_id);

    boolean addCostRecord(CostRecord record);

    List<TeamCostDto> getCostByTeam();

    boolean setBudget(Budget budget);

    List<AlertDto> getAllAlerts();

    int generateRecommendations();

    List<RecommendationDto> getAllRecommendations();
}
