package cationary;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionListener;

import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Factory for creating panels used in the Cat Dictionary application
 */
public class PanelFactory {
    private CatDictionaryPanel mainFrame;
    
    /**
     * Constructor with reference to main frame
     */
    public PanelFactory(CatDictionaryPanel mainFrame) {
        this.mainFrame = mainFrame;
    }
    
    /**
     * Creates home panel with navigation buttons
     */
    public JPanel createHomePanel(Action cationaryAction, Action quizAction, 
                                 Action loginOrProfileAction, Action adminAction) {
        JPanel homePanel = new JPanel();
        homePanel.setLayout(new BorderLayout());
        homePanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Create header panel
        JPanel headerPanel = createHeaderPanel("Cat Dictionary System");
        homePanel.add(headerPanel, BorderLayout.NORTH);
        
        // Create main content panel with proper layout for fullscreen
        JPanel mainContentPanel = new JPanel();
        mainContentPanel.setLayout(null);
        mainContentPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        homePanel.add(mainContentPanel, BorderLayout.CENTER);
        
        // Create login/profile button at top left
        JButton loginButton = createStyledButton(loginOrProfileAction);
        loginButton.setBounds(10, 10, 150, 35);
        mainContentPanel.add(loginButton);
        
        // Create admin button at top right if available
        if (adminAction != null) {
            JButton adminButton = createStyledButton(adminAction);
            adminButton.setBounds(660, 10, 130, 35);
            mainContentPanel.add(adminButton);
        }
        
        // Create main menu buttons - positioned relative to panel size
        JButton cationaryButton = createStyledButton(cationaryAction);
        cationaryButton.setBounds(201, 50, 145, 45);
        cationaryButton.setFont(UIStyleManager.MENU_BUTTON_FONT);
        mainContentPanel.add(cationaryButton);
        
        JButton quizButton = createStyledButton(quizAction);
        quizButton.setBounds(383, 50, 145, 45);
        quizButton.setFont(UIStyleManager.MENU_BUTTON_FONT);
        mainContentPanel.add(quizButton);
        
        // Create welcome text
        JTextArea welcomeText = UIStyleManager.createTextArea(
            "Welcome to the Cationary system, an all-inclusive interactive program for cat learning.",
            165, 110, 400, 63);
        welcomeText.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIStyleManager.PRIMARY_COLOR),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        mainContentPanel.add(welcomeText);
        
        // Create panel button container that adapts to fullscreen
        JPanel panelButtonsContainer = new JPanel();
        panelButtonsContainer.setBounds(10, 200, 764, 280);
        panelButtonsContainer.setBackground(UIStyleManager.SECONDARY_COLOR);
        panelButtonsContainer.setLayout(new GridLayout(1, 3, 20, 0));
        mainContentPanel.add(panelButtonsContainer);
        
        // Add card panels with better descriptions
        panelButtonsContainer.add(createInfoCard("Panel 1", "Explore fascinating facts about cat biology, behavior, and history", "PANEL1"));
        panelButtonsContainer.add(createInfoCard("Panel 2", "Learn about cat communication, intelligence, and social behavior", "PANEL2"));
        panelButtonsContainer.add(createInfoCard("Panel 3", "Discover essential tips for proper cat care and wellbeing", "PANEL3"));
        
        // Add component listener to adjust layout for fullscreen
        homePanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int width = homePanel.getWidth();
                int height = homePanel.getHeight();
                
                // Adjust panel container size and position for fullscreen
                panelButtonsContainer.setBounds(
                    width / 20,            // 5% from left
                    height / 3,            // 33% from top
                    width - (width / 10),  // 90% of width
                    height / 2             // 50% of height
                );
                
                // Adjust positions of other elements based on panel size
                cationaryButton.setBounds(width / 4, 50, 145, 45);
                quizButton.setBounds(width / 2, 50, 145, 45);
                welcomeText.setBounds(width / 5, 110, width / 2, 63);
                
                // Adjust admin button position for fullscreen if it exists
                if (adminAction != null) {
                    // Find the admin button
                    for (java.awt.Component comp : mainContentPanel.getComponents()) {
                        if (comp instanceof JButton && 
                                ((JButton)comp).getAction() == adminAction) {
                            comp.setBounds(width - 140, 10, 130, 35);
                            break;
                        }
                    }
                }
            }
        });
        
        return homePanel;
    }
    
    /**
     * Creates cationary panel with breed information
     */
    public JPanel createCationaryPanel(DBInitializer dbConnector) {
        JPanel cationaryPanel = new JPanel();
        cationaryPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        cationaryPanel.setLayout(new BorderLayout(10, 10));
        
        // Create header with back button
        JPanel headerPanel = createHeaderPanelWithBackButton("Cationary", "HOME");
        cationaryPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Create content panel
        JPanel contentPanel = createContentPanel();
        cationaryPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Populate with database content
        ActionListener homeAction = e -> mainFrame.showPanel("HOME");
        dbConnector.populateCationaryPanel(contentPanel, homeAction);
        
        return cationaryPanel;
    }
    
    /**
     * Creates quiz panel 
     */
    public JPanel createQuizPanel(DBInitializer dbConnector) {
        JPanel quizPanel = new JPanel();
        quizPanel.setLayout(new BorderLayout(10, 10));
        quizPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Create header with back button
        JPanel headerPanel = createHeaderPanelWithBackButton("Quiz", "HOME");
        quizPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Create content panel
        JPanel contentPanel = createContentPanel();
        quizPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Populate with quiz content
        ActionListener homeAction = e -> mainFrame.showPanel("HOME");
        dbConnector.populateQuizPanel(contentPanel, homeAction);
        
        return quizPanel;
    }
    
    /**
     * Creates standard panel with content based on title
     */
    public JPanel createStandardPanel(String title, String contentTitle, String contentText) {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(UIStyleManager.SECONDARY_COLOR);
        
        // Create header
        JPanel headerPanel = createHeaderPanel(title);
        panel.add(headerPanel, BorderLayout.NORTH);
        
        // Create center panel with null layout for absolute positioning
        JPanel centerPanel = new JPanel(null);
        centerPanel.setBackground(UIStyleManager.SECONDARY_COLOR);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        // Create back button
        JButton homeButton = createBackButton("HOME");
        homeButton.setBounds(10, 10, 150, 35);
        centerPanel.add(homeButton);
        
        // Create content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setBounds(150, 60, 500, 400);  // Increased height for more content
        contentPanel.setBackground(UIStyleManager.WHITE);
        contentPanel.setBorder(UIStyleManager.createPanelBorder());
        contentPanel.setLayout(null);
        centerPanel.add(contentPanel);
        
        // Add content
        JLabel titleLabel = new JLabel(contentTitle);
        titleLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        titleLabel.setBounds(20, 20, 300, 30);
        contentPanel.add(titleLabel);
        
        // Create a scrollable text area for the content
        JTextArea textContent = new JTextArea();
        textContent.setFont(UIStyleManager.TEXT_FONT);
        textContent.setLineWrap(true);
        textContent.setWrapStyleWord(true);
        textContent.setEditable(false);
        textContent.setBackground(UIStyleManager.WHITE);
        
        // Set the content based on which panel we're creating
        if (title.equals("Panel 1")) {
            textContent.setText(
                "CAT FACTS AND INFORMATION\n\n" +
                "• Cats have been domesticated for around 4,000 years, but they still retain many of their wild instincts.\n\n" +
                "• A cat's whiskers are the same width as its body, helping it determine if it can fit through openings.\n\n" +
                "• Cats spend about 70% of their lives sleeping, which equals around 13-16 hours per day.\n\n" +
                "• A group of cats is called a clowder, a male cat is called a tom, and a female cat is called a queen.\n\n" +
                "• Cats have 32 muscles in each ear, allowing them to independently rotate their ears 180 degrees.\n\n" +
                "• Cats can make over 100 different vocal sounds, while dogs can only make about 10.\n\n" +
                "• A cat's nose print is as unique as a human's fingerprint – no two are the same.\n\n" +
                "• Most cats have no eyelashes, but they have an extra eyelid called a nictitating membrane that protects their eyes.\n\n" +
                "• Cats have a specialized collarbone that allows them to always land on their feet when falling from heights.\n\n" +
                "• A cat can jump up to six times its length in a single bound, making them excellent hunters and climbers."
            );
        } else if (title.equals("Panel 2")) {
            textContent.setText(
                "MORE CAT INFORMATION\n\n" +
                "• Cat communication involves vocalizations, body language, and scent marking. Their meows are primarily used to communicate with humans, not other cats.\n\n" +
                "• Purring typically indicates contentment, but cats also purr when in pain or stressed as a self-soothing mechanism. The frequency of purring (25-150 Hz) can promote healing and bone density.\n\n" +
                "• Cats have excellent night vision and can see in light levels six times lower than humans. Their eyes contain a reflective layer called the tapetum lucidum that enhances available light.\n\n" +
                "• A cat's sense of smell is 14 times stronger than a human's, with over 200 million odor sensors in their nose.\n\n" +
                "• Cats can hear ultrasonic sounds that humans and even dogs cannot detect, helping them locate small prey like mice.\n\n" +
                "• The oldest known pet cat was found in a 9,500-year-old grave on the Mediterranean island of Cyprus.\n\n" +
                "• Cats were worshipped in ancient Egypt, and killing one was considered a capital crime. When an Egyptian family's cat died, family members would shave their eyebrows as a sign of mourning.\n\n" +
                "• A cat's brain structure is 90% similar to a human's, and they have more neural connections than dogs.\n\n" +
                "• Unlike dogs, cats do not have a sweet taste receptor and cannot taste sweetness."
            );
        } else if (title.equals("Panel 3")) {
            textContent.setText(
                "CAT CARE TIPS\n\n" +
                "• Nutrition: Feed your cat high-quality cat food appropriate for their age, weight, and health status. An adult cat typically needs 20-30 calories per pound of body weight daily.\n\n" +
                "• Hydration: Always provide fresh water. Consider a cat fountain, as many cats prefer running water.\n\n" +
                "• Litter Box: Provide one litter box per cat, plus one extra. Clean daily and place boxes in quiet, accessible locations.\n\n" +
                "• Grooming: Brush short-haired cats weekly and long-haired cats daily to reduce hairballs and shedding.\n\n" +
                "• Dental Care: Brush your cat's teeth regularly with cat-specific toothpaste or provide dental treats recommended by your veterinarian.\n\n" +
                "• Scratching: Provide appropriate scratching surfaces to maintain claw health and prevent furniture damage.\n\n" +
                "• Playtime: Schedule daily play sessions to provide exercise and mental stimulation. Rotate toys to maintain interest.\n\n" +
                "• Veterinary Care: Schedule annual check-ups, stay current on vaccinations, and consider microchipping for identification.\n\n" +
                "• Indoor Safety: Secure windows, remove toxic plants, and hide electrical cords to create a safe environment.\n\n" +
                "• Enrichment: Create vertical spaces for climbing and provide hiding spots for security and comfort."
            );
        } else {
            textContent.setText(contentText);
        }
        
        // Create a scroll pane for the text content
        JScrollPane scrollPane = new JScrollPane(textContent);
        scrollPane.setBounds(20, 60, 460, 320);
        contentPanel.add(scrollPane);
        
        // Add component listener to adjust layout for fullscreen
        centerPanel.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentResized(java.awt.event.ComponentEvent evt) {
                int width = centerPanel.getWidth();
                int height = centerPanel.getHeight();
                
                // Center the content panel
                contentPanel.setBounds(
                    (width - 500) / 2,    // Center horizontally
                    (height - 400) / 2,    // Center vertically
                    500,                   // Fixed width
                    400                    // Fixed height
                );
                
                // Adjust scroll pane to fit content panel
                scrollPane.setBounds(20, 60, contentPanel.getWidth() - 40, contentPanel.getHeight() - 100);
            }
        });
        
        return panel;
    }
    
    /**
     * Creates info card for home panel
     */
    private JPanel createInfoCard(String title, String description, String destination) {
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BorderLayout());
        cardPanel.setBackground(UIStyleManager.WHITE);
        cardPanel.setBorder(UIStyleManager.createPanelBorder());
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        titleLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        cardPanel.add(titleLabel, BorderLayout.NORTH);
        
        JTextArea descriptionText = new JTextArea(description);
        descriptionText.setFont(UIStyleManager.TEXT_FONT);
        descriptionText.setLineWrap(true);
        descriptionText.setWrapStyleWord(true);
        descriptionText.setEditable(false);
        descriptionText.setBackground(UIStyleManager.WHITE);
        cardPanel.add(descriptionText, BorderLayout.CENTER);
        
        // Create button for this card
        JButton cardButton = createStyledButton(title, e -> mainFrame.showPanel(destination));
        cardPanel.add(cardButton, BorderLayout.SOUTH);
        
        return cardPanel;
    }
    
    /**
     * Creates header panel with title
     */
    private JPanel createHeaderPanel(String title) {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(0, 60));
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(UIStyleManager.WHITE);
        titleLabel.setFont(UIStyleManager.HEADER_FONT);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    /**
     * Creates header panel with back button
     */
    private JPanel createHeaderPanelWithBackButton(String title, String backDestination) {
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(UIStyleManager.PRIMARY_COLOR);
        headerPanel.setPreferredSize(new Dimension(0, 60));
        headerPanel.setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setForeground(UIStyleManager.WHITE);
        titleLabel.setFont(UIStyleManager.HEADER_FONT);
        headerPanel.add(titleLabel, BorderLayout.CENTER);
        
        // Create back button
        JButton backButton = createStyledButton("Back to Home", e -> mainFrame.showPanel(backDestination));
        backButton.setPreferredSize(new Dimension(150, 40));
        
        // Create button wrapper panel
        JPanel buttonWrapperPanel = new JPanel(new BorderLayout());
        buttonWrapperPanel.setBackground(UIStyleManager.PRIMARY_COLOR);
        buttonWrapperPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonWrapperPanel.add(backButton, BorderLayout.WEST);
        
        headerPanel.add(buttonWrapperPanel, BorderLayout.WEST);
        
        return headerPanel;
    }
    
    /**
     * Creates back button to return to specified destination
     */
    private JButton createBackButton(String destination) {
        return createStyledButton("Back to Home", e -> mainFrame.showPanel(destination));
    }
    
    /**
     * Creates standard content panel with border
     */
    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel();
        contentPanel.setBackground(UIStyleManager.WHITE);
        contentPanel.setBorder(UIStyleManager.createPanelBorder());
        return contentPanel;
    }
    
    /**
     * Creates styled button with text and action listener
     */
    private JButton createStyledButton(String text, ActionListener listener) {
        JButton button = new JButton(text);
        UIStyleManager.styleButton(button);
        button.addActionListener(listener);
        return button;
    }
    
    /**
     * Creates styled button with an Action
     */
    private JButton createStyledButton(Action action) {
        JButton button = new JButton(action);
        UIStyleManager.styleButton(button);
        return button;
    }
}