package admintools;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import cationary.UIStyleManager;

/**
 * Admin panel for managing cat breed data in the database.
 */
public class AdminPanel extends JPanel {
    
    private static final long serialVersionUID = 1L;
    private AdminController controller;
    
    // Form fields for adding a new breed
    private JTextField nameField;
    private JTextField originField;
    private JTextField lifeExpectancyField;
    private JTextArea groomingField;
    private JTextArea dietField;
    
    // Multi-select components for health issues and tendencies
    private JList<String> healthIssuesList;
    private DefaultListModel<String> healthIssuesModel;
    private JList<String> tendenciesList;
    private DefaultListModel<String> tendenciesModel;
    private JComboBox<String> intensityCombo;
    private JSlider prevalenceSlider;
    
    /**
     * Creates a new AdminPanel.
     */
    public AdminPanel(ActionListener homeAction, AdminController controller) {
        setLayout(new BorderLayout());
        setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Store controller
        this.controller = controller;
        
        // Create header panel
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);
        
        // Create form panel
        JPanel formPanel = createFormPanel();
        JScrollPane scrollPane = new JScrollPane(formPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(scrollPane, BorderLayout.CENTER);
        
        // Create button panel
        JPanel buttonPanel = createButtonPanel(homeAction);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Load data for dropdowns
        loadFormData();
    }
    
    /**
     * Creates the header panel with title.
     */
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("Admin - Add New Cat Breed", SwingConstants.CENTER);
        titleLabel.setForeground(UIStyleManager.WHITE);
        titleLabel.setFont(UIStyleManager.HEADER_FONT);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    /**
     * Creates the form panel with input fields.
     */
    private JPanel createFormPanel() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UIStyleManager.WHITE);
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Basic information section
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel basicInfoLabel = new JLabel("Basic Information");
        basicInfoLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        basicInfoLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        formPanel.add(basicInfoLabel, gbc);
        
        // Name field
        gbc.gridy++;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Breed Name:"), gbc);
        
        gbc.gridx = 1;
        nameField = new JTextField(20);
        formPanel.add(nameField, gbc);
        
        // Origin field
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Origin:"), gbc);
        
        gbc.gridx = 1;
        originField = new JTextField(20);
        formPanel.add(originField, gbc);
        
        // Life expectancy field
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Life Expectancy:"), gbc);
        
        gbc.gridx = 1;
        lifeExpectancyField = new JTextField(20);
        formPanel.add(lifeExpectancyField, gbc);
        
        // Care information section
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JLabel careInfoLabel = new JLabel("Care Information");
        careInfoLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        careInfoLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        formPanel.add(careInfoLabel, gbc);
        
        // Grooming field
        gbc.gridy++;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Grooming Needs:"), gbc);
        
        gbc.gridx = 1;
        groomingField = new JTextArea(3, 20);
        groomingField.setLineWrap(true);
        groomingField.setWrapStyleWord(true);
        JScrollPane groomingScroll = new JScrollPane(groomingField);
        formPanel.add(groomingScroll, gbc);
        
        // Diet field
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Diet Recommendations:"), gbc);
        
        gbc.gridx = 1;
        dietField = new JTextArea(3, 20);
        dietField.setLineWrap(true);
        dietField.setWrapStyleWord(true);
        JScrollPane dietScroll = new JScrollPane(dietField);
        formPanel.add(dietScroll, gbc);
        
        // Health issues section
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JLabel healthLabel = new JLabel("Health Issues");
        healthLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        healthLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        formPanel.add(healthLabel, gbc);
        
        // Health issues list
        gbc.gridy++;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Select Health Issues:"), gbc);
        
        gbc.gridx = 1;
        healthIssuesModel = new DefaultListModel<>();
        healthIssuesList = new JList<>(healthIssuesModel);
        healthIssuesList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane healthScroll = new JScrollPane(healthIssuesList);
        healthScroll.setPreferredSize(new Dimension(200, 100));
        formPanel.add(healthScroll, gbc);
        
        // Prevalence slider
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Prevalence (%):"), gbc);
        
        gbc.gridx = 1;
        prevalenceSlider = new JSlider(0, 100, 10);
        prevalenceSlider.setMajorTickSpacing(20);
        prevalenceSlider.setMinorTickSpacing(5);
        prevalenceSlider.setPaintTicks(true);
        prevalenceSlider.setPaintLabels(true);
        formPanel.add(prevalenceSlider, gbc);
        
        // Tendencies section
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 2;
        JLabel tendenciesLabel = new JLabel("Tendencies");
        tendenciesLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        tendenciesLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        formPanel.add(tendenciesLabel, gbc);
        
        // Tendencies list
        gbc.gridy++;
        gbc.gridwidth = 1;
        formPanel.add(new JLabel("Select Tendencies:"), gbc);
        
        gbc.gridx = 1;
        tendenciesModel = new DefaultListModel<>();
        tendenciesList = new JList<>(tendenciesModel);
        tendenciesList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane tendenciesScroll = new JScrollPane(tendenciesList);
        tendenciesScroll.setPreferredSize(new Dimension(200, 100));
        formPanel.add(tendenciesScroll, gbc);
        
        // Intensity combo
        gbc.gridx = 0;
        gbc.gridy++;
        formPanel.add(new JLabel("Intensity (1-5):"), gbc);
        
        gbc.gridx = 1;
        String[] intensities = {"1", "2", "3", "4", "5"};
        intensityCombo = new JComboBox<>(intensities);
        intensityCombo.setSelectedIndex(2); // Default to 3
        formPanel.add(intensityCombo, gbc);
        
        return formPanel;
    }
    
    /**
     * Creates the button panel with action buttons.
     */
    private JPanel createButtonPanel(ActionListener homeAction) {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Home button
        JButton homeButton = new JButton("Back to Home");
        UIStyleManager.styleButton(homeButton);
        homeButton.addActionListener(homeAction);
        buttonPanel.add(homeButton);
        
        // Reset form button
        JButton resetButton = new JButton("Reset Form");
        UIStyleManager.styleButton(resetButton);
        resetButton.addActionListener(e -> resetForm());
        buttonPanel.add(resetButton);
        
        // Save button
        JButton saveButton = new JButton("Save Cat Breed");
        UIStyleManager.styleButton(saveButton);
        saveButton.addActionListener(e -> saveBreed());
        buttonPanel.add(saveButton);
        
        return buttonPanel;
    }
    
    /**
     * Loads data for dropdown menus from the database.
     */
    private void loadFormData() {
        try {
            // Load health issues
            List<String> healthIssues = controller.getAllHealthIssues();
            for (String issue : healthIssues) {
                healthIssuesModel.addElement(issue);
            }
            
            // Load tendencies
            List<String> tendencies = controller.getAllTendencies();
            for (String tendency : tendencies) {
                tendenciesModel.addElement(tendency);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error loading form data: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    /**
     * Resets the form to its initial state.
     */
    private void resetForm() {
        nameField.setText("");
        originField.setText("");
        lifeExpectancyField.setText("");
        groomingField.setText("");
        dietField.setText("");
        healthIssuesList.clearSelection();
        tendenciesList.clearSelection();
        intensityCombo.setSelectedIndex(2); // Default to 3
        prevalenceSlider.setValue(10); // Default to 10%
    }
    
    /**
     * Validates form inputs and saves the breed to the database.
     */
    private void saveBreed() {
        // Validate required fields
        if (nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Breed name is required", 
                "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Get form values
        String name = nameField.getText().trim();
        String origin = originField.getText().trim();
        String lifeExpectancy = lifeExpectancyField.getText().trim();
        String grooming = groomingField.getText().trim();
        String diet = dietField.getText().trim();
        
        List<String> selectedHealthIssues = healthIssuesList.getSelectedValuesList();
        List<String> selectedTendencies = tendenciesList.getSelectedValuesList();
        
        int intensity = Integer.parseInt((String) intensityCombo.getSelectedItem());
        float prevalence = prevalenceSlider.getValue() / 100.0f;
        
        try {
            // Save breed data
            boolean success = controller.addNewBreed(
                name, origin, lifeExpectancy, grooming, diet,
                selectedHealthIssues, selectedTendencies,
                intensity, prevalence);
            
            if (success) {
                JOptionPane.showMessageDialog(this, 
                    "Cat breed '" + name + "' added successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
                resetForm();
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Error saving breed: " + e.getMessage(), 
                "Database Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}