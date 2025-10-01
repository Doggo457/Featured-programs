package cationary;

import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Panel for displaying cat breed information in a tile format.
 */
@SuppressWarnings("unused")
public class CationaryPanel extends JPanel {
    
    private static final long serialVersionUID = 1L;
    private CationaryController controller;
    
    private BreedTilesPanel tilesPanel;
    private BreedDetailPanel detailPanel;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private JTextField searchField;
    
    /**
     * Creates a new CationaryPanel.
     */
    public CationaryPanel(ActionListener homeAction, CationaryController controller) {
        setLayout(new BorderLayout());
        setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Store controller
        this.controller = controller;
        
        // Set this view in the controller
        controller.setView(this);
        
        // Create header panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Create main panel with card layout
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        add(mainPanel, BorderLayout.CENTER);
        
        // Create tiles panel
        tilesPanel = new BreedTilesPanel(controller, this::showBreedDetails);
        mainPanel.add(tilesPanel, "TILES");
        
        // Create detail panel (initially empty)
        detailPanel = new BreedDetailPanel(controller, () -> cardLayout.show(mainPanel, "TILES"));
        mainPanel.add(detailPanel, "DETAIL");
        
        // Initially show tiles panel
        cardLayout.show(mainPanel, "TILES");
        
        // Populate the tiles
        tilesPanel.populateBreedTiles();
    }
    
    /**
     * Creates the header panel with title and search functionality.
     */
    private JPanel createHeaderPanel() {
        HeaderPanel headerPanel = new HeaderPanel();
        
        // Add search functionality
        searchField = headerPanel.getSearchField();
        headerPanel.setSearchAction(this::performSearch);
        
        return headerPanel;
    }
    
    /**
     * Performs a search based on the search field text
     */
    private void performSearch(ActionEvent e) {
        String searchTerm = searchField.getText().trim().toLowerCase();
        tilesPanel.searchBreeds(searchTerm);
    }
    
    /**
     * Shows detailed information for a breed.
     */
    private void showBreedDetails(int breedId) {
        try {
            detailPanel.displayBreedDetails(breedId);
            cardLayout.show(mainPanel, "DETAIL");
        } catch (SQLException e) {
            controller.showErrorMessage(this, 
                "Error loading breed details: " + e.getMessage(), 
                "Database Error");
            e.printStackTrace();
        }
    }
}