package cationary;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;

/**
 * Manages UI styling for the Cat Dictionary application
 */
public class UIStyleManager {
    // UI Colors
    public static final Color PRIMARY_COLOR = new Color(70, 130, 180); // Steel blue
    public static final Color SECONDARY_COLOR = new Color(245, 245, 245); // Light gray
    public static final Color WHITE = Color.WHITE;
    
    // Fonts
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 30);
    public static final Font SUBHEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font TEXT_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font MENU_BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 16);
    
    /**
     * Set up UI manager defaults for consistent look and feel
     */
    public static void setupUIDefaults() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
            // Customize UI elements globally
            UIManager.put("Button.background", new Color(245, 245, 245));
            UIManager.put("Button.foreground", new Color(70, 130, 180));
            UIManager.put("Panel.background", new Color(250, 250, 250));
            UIManager.put("TextArea.background", Color.WHITE);
            UIManager.put("Label.foreground", new Color(50, 50, 50));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Creates a standard compound border for panels
     */
    public static javax.swing.border.Border createPanelBorder() {
        return BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 1, true),
            BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }
    
    /**
     * Creates a styled text area with specified bounds
     */
    public static JTextArea createTextArea(String text, int x, int y, int width, int height) {
        JTextArea textArea = new JTextArea();
        textArea.setText(text);
        textArea.setBounds(x, y, width, height);
        textArea.setFont(TEXT_FONT);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);
        textArea.setBackground(WHITE);
        textArea.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        return textArea;
    }
    
    /**
     * Applies consistent styling to a button
     */
    public static void styleButton(JButton button) {
        button.setBackground(SECONDARY_COLOR);
        button.setForeground(PRIMARY_COLOR);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(PRIMARY_COLOR, 1, true),
            BorderFactory.createEmptyBorder(8, 15, 8, 15)));
        button.setFont(BUTTON_FONT);
    }
}