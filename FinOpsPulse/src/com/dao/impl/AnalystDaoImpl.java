package com.dao.impl;

import com.dao.AnalystDao;
import com.dto.AlertDto;
import com.dto.RecommendationDto;
import com.dto.ResourceDto;
import com.dto.TeamCostDto;
import com.exception.InvalidInputException;
import com.model.Budget;
import com.model.CloudAccount;
import com.model.CostRecord;
import com.model.Resource;
import com.repository.AnalystRepository;

import java.util.List;


// Checks the input before it goes to the database
public class AnalystDaoImpl implements AnalystDao {

    AnalystRepository analystRepository = new AnalystRepository();

    // Provider must be in the list and the name cannot be empty
    @Override
    public boolean addCloudAccount(CloudAccount account)
    {
        if (!List.of("AWS", "AZURE", "GCP").contains(account.getProvider())) {
            throw new InvalidInputException("Provider must be AWS, AZURE or GCP");
        }
        if (account.getAccountName().isBlank()) {
            throw new InvalidInputException("Account name cannot be empty");
        }
        return analystRepository.addCloudAccount(account);
    }

    @Override
    public List<ResourceDto> getAllResources() {
        return analystRepository.getAllResources();
    }

    // Type must be in the list and the name cannot be empty
    @Override
    public boolean addResources(Resource resource)
    {
        if(!List.of("VM","DATABASE","STORAGE").contains(resource.getResourceType())){
            throw new InvalidInputException("Resource must be only VM,DATABASE OR STORAGE");
        }
        if(resource.getResourceName().isBlank())
        {
            throw new InvalidInputException("Resource cannot be empty");
        }
        return analystRepository.addResources(resource);
    }

    // Both ids must be above 0
    @Override
    public boolean tagResources(long resourceId, long teamId) {
        if (resourceId <= 0 || teamId <= 0) {
            throw new InvalidInputException("Ids must be greater than 0");
        }
        return analystRepository.tagResources(resourceId, teamId);
    }

    // Amount cannot be negative, utilisation must be 0 to 100
    @Override
    public boolean addCostRecord(CostRecord record){
        if(record.getAmount() < 0)
        {
            throw new InvalidInputException("Amount cannot be negative");
        }

        if(record.getAvgUtilisation() < 0 || record.getAvgUtilisation() > 100)
        {
            throw new InvalidInputException("Utilisation must be between 0 and 100");
        }
        return analystRepository.addCostRecord(record);
    }


    @Override
    public List<TeamCostDto> getCostByTeam() {
        return analystRepository.getCostByTeam();
    }

    // Limit must be above 0, threshold must be 1 to 100
    @Override
    public boolean setBudget(Budget budget){
        if(budget.getMonthlyLimit() <= 0)
        {
            throw new InvalidInputException("Limit must be above 0");
        }
        if(budget.getThresholdPct() < 1 || budget.getThresholdPct()  > 100)
        {
            throw new InvalidInputException("Threshold must be between 1 and 100");
        }
        return analystRepository.setBudget(budget);
    }

    @Override
    public List<AlertDto> getAllAlerts() {
        return analystRepository.getAllAlerts();
    }

    @Override
    public int generateRecommendations() {
        return analystRepository.generateRecommendations();
    }

    @Override
    public List<RecommendationDto> getAllRecommendations() {
        return analystRepository.getAllRecommendations();
    }
}
