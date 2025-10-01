package cationary;

import java.awt.*;
import java.sql.SQLException;
import java.util.List;
import java.util.function.IntConsumer;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Panel that displays cat breed tiles.
 */
@SuppressWarnings("serial")
public class BreedTilesPanel extends JPanel {
    
    private CationaryController controller;
    private IntConsumer breedSelectAction;
    private JPanel tilesGrid;
    
    /**
     * Creates a new BreedTilesPanel.
     */
    public BreedTilesPanel(CationaryController controller, IntConsumer breedSelectAction) {
        super(new BorderLayout());
        this.controller = controller;
        this.breedSelectAction = breedSelectAction;
        
        setBackground(UIStyleManager.SECONDARY_COLOR);
        initializeComponents();
    }
    
    /**
     * Initializes the panel components.
     */
    private void initializeComponents() {
        // Create a description panel
        JPanel descPanel = new JPanel();
        descPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        descPanel.setBorder(new EmptyBorder(25, 25, 15, 25));
        
        JLabel descLabel = new JLabel("Click on a cat breed to view detailed information:");
        descLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        descLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        descPanel.add(descLabel);
        add(descPanel, BorderLayout.NORTH);
        
        // Create a scroll pane for the tiles
        tilesGrid = new JPanel();
        tilesGrid.setLayout(new GridLayout(0, 3, 20, 20));
        tilesGrid.setBackground(UIStyleManager.SECONDARY_COLOR);
        tilesGrid.setBorder(new EmptyBorder(15, 25, 25, 25));
        
        JScrollPane scrollPane = new JScrollPane(tilesGrid);
        scrollPane.setBorder(null);
        scrollPane.setBackground(UIStyleManager.SECONDARY_COLOR);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Populates the tiles panel with breed cards.
     */
    public void populateBreedTiles() {
        try {
            // Remove any existing components
            tilesGrid.removeAll();
            
            // Get all breeds from the controller
            List<Object[]> breeds = controller.getAllBreeds();
            
            for (Object[] breed : breeds) {
                int breedId = (Integer) breed[0];
                String breedName = (String) breed[1];
                String origin = (String) breed[2];
                
                JPanel tilePanel = createBreedTile(breedId, breedName, origin);
                tilesGrid.add(tilePanel);
            }
            
            tilesGrid.revalidate();
            tilesGrid.repaint();
            
        } catch (SQLException e) {
            controller.showErrorMessage(this, 
                "Error loading breed data: " + e.getMessage(), 
                "Database Error");
            e.printStackTrace();
        }
    }
    
    /**
     * Searches breeds by the given search term.
     */
    public void searchBreeds(String searchTerm) {
        if (searchTerm.isEmpty()) {
            // If search is empty, show all breeds
            populateBreedTiles();
            return;
        }
        
        try {
            // Remove any existing components
            tilesGrid.removeAll();
            
            // Get matching breeds from the controller
            List<Object[]> breeds = controller.searchBreeds(searchTerm);
            
            if (breeds.isEmpty()) {
                // No matches found - add a message
                JPanel noResultsPanel = new JPanel(new BorderLayout());
                noResultsPanel.setBackground(UIStyleManager.WHITE);
                noResultsPanel.setBorder(new CompoundBorder(
                    new LineBorder(new Color(220, 220, 220), 1, true),
                    new EmptyBorder(20, 20, 20, 20)
                ));
                
                JLabel noResultsLabel = new JLabel("No breeds found matching '" + searchTerm + "'", SwingConstants.CENTER);
                noResultsLabel.setFont(new Font("Segoe UI", Font.ITALIC, 16));
                noResultsLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
                
                noResultsPanel.add(noResultsLabel, BorderLayout.CENTER);
                tilesGrid.add(noResultsPanel);
            } else {
                // Add matching breeds to grid
                for (Object[] breed : breeds) {
                    int breedId = (Integer) breed[0];
                    String breedName = (String) breed[1];
                    String origin = (String) breed[2];
                    
                    JPanel tilePanel = createBreedTile(breedId, breedName, origin);
                    tilesGrid.add(tilePanel);
                }
            }
            
            tilesGrid.revalidate();
            tilesGrid.repaint();
            
        } catch (SQLException e) {
            controller.showErrorMessage(this, 
                "Error searching breed data: " + e.getMessage(), 
                "Database Error");
            e.printStackTrace();
        }
    }
    
    /**
     * Creates a tile for a cat breed.
     */
    private JPanel createBreedTile(int breedId, String breedName, String origin) {
        BreedTile tile = new BreedTile(breedId, breedName, origin, breedSelectAction);
        return tile;
    }
}