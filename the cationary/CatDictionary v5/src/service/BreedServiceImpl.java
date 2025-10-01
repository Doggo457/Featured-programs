package service;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.BreedDAO;
import dao.CareInfoDAO;
import dao.HealthIssueDAO;
import dao.TendencyDAO;

/**
 * Implementation of the BreedService interface
 */
public class BreedServiceImpl implements BreedService {
    private final BreedDAO breedDAO;
    private final CareInfoDAO careInfoDAO;
    private final TendencyDAO tendencyDAO;
    private final HealthIssueDAO healthIssueDAO;
    
    /**
     * Creates a new BreedServiceImpl with the specified DAOs
     */
    public BreedServiceImpl(BreedDAO breedDAO, CareInfoDAO careInfoDAO, 
                         TendencyDAO tendencyDAO, HealthIssueDAO healthIssueDAO) {
        this.breedDAO = breedDAO;
        this.careInfoDAO = careInfoDAO;
        this.tendencyDAO = tendencyDAO;
        this.healthIssueDAO = healthIssueDAO;
    }
    
    @Override
    public List<Object[]> getAllBreeds() throws SQLException {
        if (breedDAO == null) {
            throw new SQLException("BreedDAO is not initialized");
        }
        return breedDAO.getAllBreeds();
    }
    
    @Override
    public Object[] getBreedById(int breedId) throws SQLException {
        if (breedDAO == null) {
            throw new SQLException("BreedDAO is not initialized");
        }
        return breedDAO.getBreedById(breedId);
    }
    
    @Override
    public List<Object[]> getCareInfoForBreed(int breedId) throws SQLException {
        if (careInfoDAO == null) {
            throw new SQLException("CareInfoDAO is not initialized");
        }
        return careInfoDAO.getCareInfoForBreed(breedId);
    }
    
    @Override
    public List<Object[]> getTendenciesForBreed(int breedId) throws SQLException {
        if (tendencyDAO == null) {
            throw new SQLException("TendencyDAO is not initialized");
        }
        return tendencyDAO.getTendenciesForBreed(breedId);
    }
    
    @Override
    public List<Object[]> getHealthIssuesForBreed(int breedId) throws SQLException {
        if (healthIssueDAO == null) {
            throw new SQLException("HealthIssueDAO is not initialized");
        }
        return healthIssueDAO.getHealthIssuesForBreed(breedId);
    }
    
    @Override
    public List<Object[]> searchBreeds(String searchTerm) throws SQLException {
        List<Object[]> allBreeds = getAllBreeds();
        List<Object[]> matchingBreeds = new ArrayList<>();
        
        for (Object[] breed : allBreeds) {
            String breedName = (String) breed[1];
            if (breedName.toLowerCase().contains(searchTerm.toLowerCase())) {
                matchingBreeds.add(breed);
            }
        }
        
        return matchingBreeds;
    }
}