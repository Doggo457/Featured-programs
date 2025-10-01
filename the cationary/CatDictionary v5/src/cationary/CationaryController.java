package cationary;

import java.awt.Component;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;

import service.BreedService;

/**
 * Controller class to handle the coordination between the UI and services.
 * Following the MVC pattern to separate concerns and improve maintainability.
 */
public class CationaryController implements UIFeedback {
    private final BreedService breedService;
    @SuppressWarnings("unused")
    private CationaryPanel view;
    
    /**
     * Creates a new CationaryController with the specified service.
     */
    public CationaryController(BreedService breedService) {
        this.breedService = breedService;
    }
    
    /**
     * Sets the view that this controller will manage.
     */
    public void setView(CationaryPanel view) {
        this.view = view;
    }
    
    /**
     * Gets all breeds from the database.
     */
    public List<Object[]> getAllBreeds() throws SQLException {
        return breedService.getAllBreeds();
    }
    
    /**
     * Gets breed information by ID.
     */
    public Object[] getBreedById(int breedId) throws SQLException {
        return breedService.getBreedById(breedId);
    }
    
    /**
     * Gets care information for a specific breed.
     */
    public List<Object[]> getCareInfoForBreed(int breedId) throws SQLException {
        return breedService.getCareInfoForBreed(breedId);
    }
    
    /**
     * Gets behavioral tendencies for a specific breed.
     */
    public List<Object[]> getTendenciesForBreed(int breedId) throws SQLException {
        return breedService.getTendenciesForBreed(breedId);
    }
    
    /**
     * Gets health issues for a specific breed.
     */
    public List<Object[]> getHealthIssuesForBreed(int breedId) throws SQLException {
        return breedService.getHealthIssuesForBreed(breedId);
    }
    
    /**
     * Searches for breeds matching the given search term.
     */
    public List<Object[]> searchBreeds(String searchTerm) throws SQLException {
        return breedService.searchBreeds(searchTerm);
    }
    
    /**
     * Displays an error message dialog.
     */
    @Override
    public void showErrorMessage(Component parentComponent, String message, String title) {
        JOptionPane.showMessageDialog(parentComponent, 
            message, 
            title, 
            JOptionPane.ERROR_MESSAGE);
    }
    
    /**
     * Displays an information message dialog.
     */
    @Override
    public void showInfoMessage(Component parentComponent, String message, String title) {
        JOptionPane.showMessageDialog(parentComponent, 
            message, 
            title, 
            JOptionPane.INFORMATION_MESSAGE);
    }
}