package cationary;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Header panel with title and search functionality.
 */
@SuppressWarnings("serial")
public class HeaderPanel extends JPanel {
    
    private JTextField searchField;
    private JButton searchButton;
    
    /**
     * Creates a new HeaderPanel.
     */
    public HeaderPanel() {
        super(new BorderLayout());
        
        setBackground(UIStyleManager.PRIMARY_COLOR);
        setBorder(new EmptyBorder(15, 20, 15, 20));
        
        // Add search panel
        JPanel searchPanel = createSearchPanel();
        add(searchPanel, BorderLayout.WEST);
        
        // Add title
        JLabel titleLabel = new JLabel("Cat Breed Dictionary", SwingConstants.CENTER);
        titleLabel.setFont(UIStyleManager.HEADER_FONT);
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel, BorderLayout.CENTER);
    }
    
    /**
     * Creates the search panel.
     */
    private JPanel createSearchPanel() {
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(UIStyleManager.PRIMARY_COLOR);
        
        // Create search field
        searchField = new JTextField(15);
        searchField.setFont(UIStyleManager.TEXT_FONT);
        searchField.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(8, 10, 8, 10)
        ));
        
        // Create search button
        searchButton = new JButton("Search");
        UIStyleManager.styleButton(searchButton);
        
        // Add components to search panel
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        
        return searchPanel;
    }
    
    /**
     * Gets the search field.
     */
    public JTextField getSearchField() {
        return searchField;
    }
    
    /**
     * Sets the action to perform when search is requested.
     */
    public void setSearchAction(ActionListener action) {
        searchButton.addActionListener(action);
        searchField.addActionListener(action);
    }
}