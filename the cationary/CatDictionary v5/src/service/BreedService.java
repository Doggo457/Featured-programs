package service;

import java.sql.SQLException;
import java.util.List;

/**
 * Service interface for breed-related operations
 */
public interface BreedService {
    /**
     * Gets all breeds from the database
     */
    List<Object[]> getAllBreeds() throws SQLException;
    
    /**
     * Gets breed information by ID
     */
    Object[] getBreedById(int breedId) throws SQLException;
    
    /**
     * Gets care information for a specific breed
     */
    List<Object[]> getCareInfoForBreed(int breedId) throws SQLException;
    
    /**
     * Gets behavioral tendencies for a specific breed
     */
    List<Object[]> getTendenciesForBreed(int breedId) throws SQLException;
    
    /**
     * Gets health issues for a specific breed
     */
    List<Object[]> getHealthIssuesForBreed(int breedId) throws SQLException;
    
    /**
     * Searches for breeds matching the given search term
     */
    List<Object[]> searchBreeds(String searchTerm) throws SQLException;
}