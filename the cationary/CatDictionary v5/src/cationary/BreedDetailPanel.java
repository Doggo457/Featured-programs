package cationary;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

/**
 * Panel for displaying detailed information about a specific cat breed.
 */
public class BreedDetailPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private CationaryController controller;
    private JPanel contentPanel;
    
    /**
     * Creates a new BreedDetailPanel.
     */
    public BreedDetailPanel(CationaryController controller, Runnable backAction) {
        this.controller = controller;
        setLayout(new BorderLayout(10, 10));
        setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Create the back button at top left
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Create back button
        javax.swing.JButton backButton = new javax.swing.JButton("Back to Breeds");
        UIStyleManager.styleButton(backButton);
        backButton.addActionListener(e -> backAction.run());
        buttonPanel.add(backButton);
        buttonPanel.add(Box.createHorizontalGlue());
        
        add(buttonPanel, BorderLayout.NORTH);
        
        // Create a content panel with proper layout
        contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(UIStyleManager.WHITE);
        contentPanel.setBorder(UIStyleManager.createPanelBorder());
        
        // Add scrolling support
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    /**
     * Displays detailed information for a specific breed.
     */
    public void displayBreedDetails(int breedId) throws SQLException {
        // Clear any existing content
        contentPanel.removeAll();
        
        // Get breed data
        Object[] breed = controller.getBreedById(breedId);
        
        if (breed == null) {
            throw new SQLException("Breed with ID " + breedId + " not found");
        }
        
        // Extract breed data
        String breedName = (String) breed[1];
        String origin = (String) breed[2];
        String lifeExpectancy = (String) breed[3];
        
        // Create and add breed header
        contentPanel.add(createBreedHeader(breedName, origin, lifeExpectancy));
        
        // Create and add care section
        List<Object[]> careInfo = controller.getCareInfoForBreed(breedId);
        if (!careInfo.isEmpty()) {
            contentPanel.add(Box.createVerticalStrut(20));
            contentPanel.add(createSectionHeader("Care Information"));
            contentPanel.add(createCareSection(careInfo.get(0)));
        }
        
        // Create and add tendencies section
        List<Object[]> tendencies = controller.getTendenciesForBreed(breedId);
        if (!tendencies.isEmpty()) {
            contentPanel.add(Box.createVerticalStrut(20));
            contentPanel.add(createSectionHeader("Behavioral Tendencies"));
            contentPanel.add(createTendenciesSection(tendencies));
        }
        
        // Create and add health issues section
        List<Object[]> healthIssues = controller.getHealthIssuesForBreed(breedId);
        if (!healthIssues.isEmpty()) {
            contentPanel.add(Box.createVerticalStrut(20));
            contentPanel.add(createSectionHeader("Health Issues"));
            contentPanel.add(createHealthSection(healthIssues));
        }
        
        // Refresh the panel
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    /**
     * Creates the breed header panel with basic information.
     */
    private JPanel createBreedHeader(String breedName, String origin, String lifeExpectancy) {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(UIStyleManager.WHITE);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        // Breed title
        JLabel titleLabel = new JLabel(breedName);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Basic info in grid layout
        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(UIStyleManager.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 10);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Origin
        gbc.gridx = 0;
        gbc.gridy = 0;
        infoPanel.add(new JLabel("Origin:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(new JLabel(origin), gbc);
        
        // Life expectancy
        gbc.gridx = 0;
        gbc.gridy = 1;
        infoPanel.add(new JLabel("Life Expectancy:"), gbc);
        
        gbc.gridx = 1;
        infoPanel.add(new JLabel(lifeExpectancy), gbc);
        
        headerPanel.add(infoPanel, BorderLayout.CENTER);
        
        // Add separator
        JSeparator separator = new JSeparator();
        separator.setForeground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.add(separator, BorderLayout.SOUTH);
        
        return headerPanel;
    }
    
    /**
     * Creates a section header.
     */
    private JPanel createSectionHeader(String title) {
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setBackground(UIStyleManager.WHITE);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        headerPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    /**
     * Creates the care information section.
     */
    private JPanel createCareSection(Object[] careInfo) {
        JPanel carePanel = new JPanel(new GridBagLayout());
        carePanel.setBackground(UIStyleManager.WHITE);
        carePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 10);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Extract care info (Updated to use the correct indices)
        String groomingNeeds = (String) careInfo[2];
        String dietRecommendations = (String) careInfo[3];
        
        // Grooming needs
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        carePanel.add(new JLabel("Grooming Needs:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        JLabel groomingLabel = new JLabel("<html><p>" + groomingNeeds + "</p></html>");
        carePanel.add(groomingLabel, gbc);
        
        // Diet recommendations
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        carePanel.add(new JLabel("Diet:"), gbc);
        
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        JLabel dietLabel = new JLabel("<html><p>" + dietRecommendations + "</p></html>");
        carePanel.add(dietLabel, gbc);
        
        return carePanel;
    }
    
    /**
     * Creates the tendencies section.
     */
    private JPanel createTendenciesSection(List<Object[]> tendencies) {
        JPanel tendenciesPanel = new JPanel(new GridBagLayout());
        tendenciesPanel.setBackground(UIStyleManager.WHITE);
        tendenciesPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 10);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int row = 0;
        for (Object[] tendency : tendencies) {
            // Extract tendency data
            String tendencyName = (String) tendency[1];
            String description = (String) tendency[2];
            int intensity = (Integer) tendency[3];
            
            // Tendency name
            gbc.gridx = 0;
            gbc.gridy = row;
            gbc.weightx = 0;
            tendenciesPanel.add(new JLabel(tendencyName + ":"), gbc);
            
            // Intensity stars
            gbc.gridx = 1;
            gbc.weightx = 0;
            JPanel starsPanel = createIntensityStars(intensity);
            tendenciesPanel.add(starsPanel, gbc);
            
            // Description
            gbc.gridx = 2;
            gbc.weightx = 1.0;
            JLabel descLabel = new JLabel("<html><p>" + description + "</p></html>");
            tendenciesPanel.add(descLabel, gbc);
            
            row++;
        }
        
        return tendenciesPanel;
    }
    
    /**
     * Creates a panel with star indicators for intensity.
     */
    private JPanel createIntensityStars(int intensity) {
        JPanel starsPanel = new JPanel();
        starsPanel.setLayout(new BoxLayout(starsPanel, BoxLayout.X_AXIS));
        starsPanel.setBackground(UIStyleManager.WHITE);
        
        // Use filled and unfilled circles to represent intensity
        for (int i = 1; i <= 5; i++) {
            JLabel starLabel = new JLabel(i <= intensity ? "●" : "○");
            starLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
            starsPanel.add(starLabel);
        }
        
        return starsPanel;
    }
    
    /**
     * Creates the health issues section.
     */
    private JPanel createHealthSection(List<Object[]> healthIssues) {
        JPanel healthPanel = new JPanel(new GridBagLayout());
        healthPanel.setBackground(UIStyleManager.WHITE);
        healthPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 10);
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int row = 0;
        for (Object[] issue : healthIssues) {
            // Extract health issue data
            String issueName = (String) issue[1];
            String description = (String) issue[2];
            String symptoms = (String) issue[3];
            float prevalence = (Float) issue[4];
            
            // Issue name
            gbc.gridx = 0;
            gbc.gridy = row;
            gbc.weightx = 0;
            gbc.gridwidth = 1;
            healthPanel.add(new JLabel(issueName + ":"), gbc);
            
            // Prevalence
            gbc.gridx = 1;
            gbc.weightx = 0;
            JLabel prevalenceLabel = new JLabel(String.format("%.1f%%", prevalence * 100));
            prevalenceLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
            healthPanel.add(prevalenceLabel, gbc);
            
            // Description
            gbc.gridx = 0;
            gbc.gridy = row + 1;
            gbc.weightx = 0;
            gbc.gridwidth = 1;
            healthPanel.add(new JLabel("Description:"), gbc);
            
            gbc.gridx = 1;
            gbc.gridwidth = 2;
            gbc.weightx = 1.0;
            JLabel descLabel = new JLabel("<html><p>" + description + "</p></html>");
            healthPanel.add(descLabel, gbc);
            
            // Symptoms
            gbc.gridx = 0;
            gbc.gridy = row + 2;
            gbc.weightx = 0;
            gbc.gridwidth = 1;
            healthPanel.add(new JLabel("Symptoms:"), gbc);
            
            gbc.gridx = 1;
            gbc.gridwidth = 2;
            gbc.weightx = 1.0;
            JLabel symptomsLabel = new JLabel("<html><p>" + symptoms + "</p></html>");
            healthPanel.add(symptomsLabel, gbc);
            
            // Add separator except for the last item
            if (row < healthIssues.size() - 1) {
                gbc.gridx = 0;
                gbc.gridy = row + 3;
                gbc.gridwidth = 3;
                gbc.insets = new Insets(10, 0, 10, 0);
                
                JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
                separator.setForeground(UIStyleManager.SECONDARY_COLOR);
                healthPanel.add(separator, gbc);
                
                gbc.insets = new Insets(5, 0, 5, 10);
            }
            
            row += 4;
        }
        
        return healthPanel;
    }
}