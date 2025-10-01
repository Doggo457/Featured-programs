package cationary;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import service.QuizService;

/**
 * Panel for displaying and taking quizzes in the Cat Dictionary application.
 */
public class QuizPanel extends JPanel implements UIFeedback {
    private static final long serialVersionUID = 1L;
    
    // Constants for card layout
    private static final String QUIZ_LIST_CARD = "QUIZ_LIST";
    private static final String QUIZ_QUESTION_CARD = "QUIZ_QUESTION";
    private static final String QUIZ_RESULT_CARD = "QUIZ_RESULT";
    
    // UI Components
    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JPanel quizListPanel;
    private JPanel quizQuestionPanel;
    private JPanel quizResultPanel;
    
    // Quiz service
    private QuizService quizService;
    
    // Quiz data
    private int currentQuizId = -1;
    private List<Object[]> currentQuestions;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private int totalQuestions = 0;
    
    // Question components
    private JLabel questionNumberLabel;
    private JTextArea questionTextArea;
    private JPanel optionsPanel;
    private ButtonGroup optionsGroup;
    private JButton nextButton;
    private JProgressBar progressBar;
    
    /**
     * Constructor for the Quiz Panel
     */
    public QuizPanel(ActionListener homeAction, QuizService quizService) {
        this.quizService = quizService;
        
        // Set up panel properties
        setBackground(UIStyleManager.SECONDARY_COLOR);
        setBorder(new EmptyBorder(10, 10, 10, 10));
        setLayout(new BorderLayout(10, 10));
        
        // Initialize components
        initComponents(homeAction);
        loadQuizzes();
    }
    
    /**
     * Initialize all UI components
     */
    private void initComponents(ActionListener homeAction) {
        // Create card layout and main content panel
        contentPanel = new JPanel();
        cardLayout = new CardLayout();
        contentPanel.setLayout(cardLayout);
        contentPanel.setBackground(UIStyleManager.WHITE);
        contentPanel.setBorder(UIStyleManager.createPanelBorder());
        
        // Create panels for each card
        createQuizListPanel(homeAction);
        createQuizQuestionPanel();
        createQuizResultPanel(homeAction);
        
        // Add panels to card layout
        contentPanel.add(quizListPanel, QUIZ_LIST_CARD);
        contentPanel.add(quizQuestionPanel, QUIZ_QUESTION_CARD);
        contentPanel.add(quizResultPanel, QUIZ_RESULT_CARD);
        
        // Show quiz list by default
        cardLayout.show(contentPanel, QUIZ_LIST_CARD);
        
        // Add content panel to main layout
        add(contentPanel, BorderLayout.CENTER);
    }
    
    /**
     * Create the panel that displays available quizzes
     */
    private void createQuizListPanel(ActionListener homeAction) {
        quizListPanel = new JPanel();
        quizListPanel.setLayout(new BorderLayout(10, 10));
        quizListPanel.setBackground(UIStyleManager.WHITE);
        
        // Create header panel with title and home button
        JPanel headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setBackground(UIStyleManager.WHITE);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        
        // Create header label
        JLabel headerLabel = new JLabel("Cat Quizzes", SwingConstants.CENTER);
        headerLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        headerLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        
        // Create home button
        JButton homeButton = new JButton("Back to Home");
        UIStyleManager.styleButton(homeButton);
        homeButton.addActionListener(homeAction);
        homeButton.setPreferredSize(new Dimension(130, 35));
        
        // Add components to header panel
        headerPanel.add(headerLabel, BorderLayout.CENTER);
        headerPanel.add(homeButton, BorderLayout.EAST);
        
        // Add header panel to quiz list panel
        quizListPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Create scrollable quiz list panel
        JPanel quizGridPanel = new JPanel();
        quizGridPanel.setLayout(new GridLayout(0, 1, 10, 10));
        quizGridPanel.setBackground(UIStyleManager.WHITE);
        quizGridPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane scrollPane = new JScrollPane(quizGridPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        quizListPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Store the quiz grid panel for adding quizzes later
        quizListPanel.putClientProperty("quizGridPanel", quizGridPanel);
    }
    
    /**
     * Create the panel that displays quiz questions
     */
    private void createQuizQuestionPanel() {
        quizQuestionPanel = new JPanel();
        quizQuestionPanel.setLayout(new BorderLayout(10, 10));
        quizQuestionPanel.setBackground(UIStyleManager.WHITE);
        
        // Create question number label
        questionNumberLabel = new JLabel("Question 0/0", SwingConstants.CENTER);
        questionNumberLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        questionNumberLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        quizQuestionPanel.add(questionNumberLabel, BorderLayout.NORTH);
        
        // Create center panel with question and options
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BorderLayout(10, 20));
        centerPanel.setBackground(UIStyleManager.WHITE);
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Question text area
        questionTextArea = new JTextArea();
        questionTextArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setEditable(false);
        questionTextArea.setBackground(UIStyleManager.WHITE);
        questionTextArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIStyleManager.PRIMARY_COLOR),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        // Create a scroll pane for the options
        optionsPanel = new JPanel();
        optionsPanel.setLayout(new GridLayout(0, 1, 0, 10));
        optionsPanel.setBackground(UIStyleManager.WHITE);
        optionsPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JScrollPane optionsScrollPane = new JScrollPane(optionsPanel);
        optionsScrollPane.setBorder(null);
        optionsScrollPane.setBackground(UIStyleManager.WHITE);
        
        // Add components to center panel
        centerPanel.add(questionTextArea, BorderLayout.NORTH);
        centerPanel.add(optionsScrollPane, BorderLayout.CENTER);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BorderLayout(10, 10));
        buttonPanel.setBackground(UIStyleManager.WHITE);
        
        // Progress bar
        progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setBackground(UIStyleManager.WHITE);
        progressBar.setForeground(UIStyleManager.PRIMARY_COLOR);
        
        // Next button
        nextButton = new JButton("Next");
        UIStyleManager.styleButton(nextButton);
        nextButton.addActionListener(e -> handleNextButtonClick());
        nextButton.setPreferredSize(new Dimension(100, 35));
        
        // Add components to button panel
        buttonPanel.add(progressBar, BorderLayout.CENTER);
        buttonPanel.add(nextButton, BorderLayout.EAST);
        
        // Add panels to question panel
        quizQuestionPanel.add(centerPanel, BorderLayout.CENTER);
        quizQuestionPanel.add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Create the panel that displays quiz results
     */
    private void createQuizResultPanel(ActionListener homeAction) {
        quizResultPanel = new JPanel();
        quizResultPanel.setLayout(new BorderLayout(10, 10));
        quizResultPanel.setBackground(UIStyleManager.WHITE);
        
        // Create header
        JLabel headerLabel = new JLabel("Quiz Results", SwingConstants.CENTER);
        headerLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        headerLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        quizResultPanel.add(headerLabel, BorderLayout.NORTH);
        
        // Create result panel
        JPanel resultContentPanel = new JPanel();
        resultContentPanel.setLayout(new BorderLayout(10, 20));
        resultContentPanel.setBackground(UIStyleManager.WHITE);
        resultContentPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Score panel
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        scorePanel.setBackground(UIStyleManager.WHITE);
        
        JLabel scoreLabel = new JLabel("Your Score", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        
        JLabel scoreValueLabel = new JLabel("0%", SwingConstants.CENTER);
        scoreValueLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        scoreValueLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        
        scorePanel.add(scoreLabel);
        scorePanel.add(scoreValueLabel);
        
        // Save the scoreValueLabel for updating later
        quizResultPanel.putClientProperty("scoreValueLabel", scoreValueLabel);
        
        // Details panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 10));
        detailsPanel.setBackground(UIStyleManager.WHITE);
        
        JLabel correctLabel = new JLabel("Correct: 0", SwingConstants.CENTER);
        correctLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        correctLabel.setForeground(new Color(0, 150, 0));
        
        JLabel incorrectLabel = new JLabel("Incorrect: 0", SwingConstants.CENTER);
        incorrectLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        incorrectLabel.setForeground(new Color(220, 0, 0));
        
        detailsPanel.add(correctLabel);
        detailsPanel.add(incorrectLabel);
        
        // Save the detail labels for updating later
        quizResultPanel.putClientProperty("correctLabel", correctLabel);
        quizResultPanel.putClientProperty("incorrectLabel", incorrectLabel);
        
        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(UIStyleManager.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
        
        JButton tryAgainButton = new JButton("Try Again");
        UIStyleManager.styleButton(tryAgainButton);
        tryAgainButton.addActionListener(e -> startQuiz(currentQuizId));
        
        JButton returnButton = new JButton("Return to Quizzes");
        UIStyleManager.styleButton(returnButton);
        returnButton.addActionListener(e -> cardLayout.show(contentPanel, QUIZ_LIST_CARD));
        
        JButton homeButton = new JButton("Back to Home");
        UIStyleManager.styleButton(homeButton);
        homeButton.addActionListener(homeAction);
        
        buttonPanel.add(tryAgainButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(homeButton);
        
        // Add components to result content panel
        resultContentPanel.add(scorePanel, BorderLayout.NORTH);
        resultContentPanel.add(detailsPanel, BorderLayout.CENTER);
        resultContentPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add result content to panel
        quizResultPanel.add(resultContentPanel, BorderLayout.CENTER);
    }
    
    /**
     * Load available quizzes from the database
     */
    private void loadQuizzes() {
        try {
            // Get quiz grid panel
            JPanel quizGridPanel = (JPanel) quizListPanel.getClientProperty("quizGridPanel");
            quizGridPanel.removeAll();
            
            // Get all quizzes from database
            List<Object[]> quizzes = quizService.getAllQuizzes();
            
            // Add each quiz as a panel
            for (Object[] quiz : quizzes) {
                int quizId = (Integer) quiz[0];
                String quizName = (String) quiz[1];
                String description = (String) quiz[2];
                String difficulty = (String) quiz[3];
                
                // Create quiz panel
                JPanel quizItemPanel = createQuizItemPanel(quizId, quizName, description, difficulty);
                quizGridPanel.add(quizItemPanel);
            }
            
            // Refresh UI
            quizGridPanel.revalidate();
            quizGridPanel.repaint();
            
        } catch (SQLException e) {
            showErrorMessage(this, "Error loading quizzes: " + e.getMessage(), "Database Error");
            e.printStackTrace();
        }
    }
    
    /**
     * Create a panel representing a single quiz in the list
     */
    private JPanel createQuizItemPanel(int quizId, String quizName, String description, String difficulty) {
        JPanel quizItemPanel = new JPanel();
        quizItemPanel.setLayout(new BorderLayout(10, 10));
        quizItemPanel.setBackground(UIStyleManager.WHITE);
        quizItemPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, UIStyleManager.SECONDARY_COLOR),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Create info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BorderLayout(5, 5));
        infoPanel.setBackground(UIStyleManager.WHITE);
        
        // Quiz name
        JLabel nameLabel = new JLabel(quizName);
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        nameLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        infoPanel.add(nameLabel, BorderLayout.NORTH);
        
        // Quiz description
        JTextArea descriptionArea = new JTextArea(description);
        descriptionArea.setFont(UIStyleManager.TEXT_FONT);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setEditable(false);
        descriptionArea.setBackground(UIStyleManager.WHITE);
        descriptionArea.setBorder(null);
        infoPanel.add(descriptionArea, BorderLayout.CENTER);
        
        // Difficulty label
        JLabel difficultyLabel = new JLabel("Difficulty: " + difficulty);
        difficultyLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        infoPanel.add(difficultyLabel, BorderLayout.SOUTH);
        
        // Start button
        JButton startButton = new JButton("Start Quiz");
        UIStyleManager.styleButton(startButton);
        startButton.addActionListener(e -> startQuiz(quizId));
        startButton.setPreferredSize(new Dimension(120, 35));
        
        // Add components to panel
        quizItemPanel.add(infoPanel, BorderLayout.CENTER);
        quizItemPanel.add(startButton, BorderLayout.EAST);
        
        return quizItemPanel;
    }
    
    /**
     * Start a quiz with the given ID
     */
    private void startQuiz(int quizId) {
        try {
            // Set current quiz
            currentQuizId = quizId;
            
            // Load questions for this quiz
            currentQuestions = quizService.getQuestionsForQuiz(quizId);
            totalQuestions = currentQuestions.size();
            
            // Check if there are questions
            if (totalQuestions == 0) {
                showInfoMessage(this, "This quiz has no questions yet.", "Quiz Information");
                return;
            }
            
            // Reset quiz state
            currentQuestionIndex = 0;
            correctAnswers = 0;
            
            // Start with the first question
            showCurrentQuestion();
            
            // Show the question card
            cardLayout.show(contentPanel, QUIZ_QUESTION_CARD);
            
        } catch (SQLException e) {
            showErrorMessage(this, "Error starting quiz: " + e.getMessage(), "Database Error");
            e.printStackTrace();
        }
    }
    
    /**
     * Show the current question
     */
    private void showCurrentQuestion() {
        // Update question number
        questionNumberLabel.setText("Question " + (currentQuestionIndex + 1) + "/" + totalQuestions);
        
        // Update progress bar
        int progress = (int) (((double) currentQuestionIndex / totalQuestions) * 100);
        progressBar.setValue(progress);
        
        // Get current question
        Object[] question = currentQuestions.get(currentQuestionIndex);
        int questionId = (Integer) question[0];
        String questionText = (String) question[1];
        
        // Set question text
        questionTextArea.setText(questionText);
        
        // Create options
        createOptionsForQuestion(questionId);
        
        // Update button text
        if (currentQuestionIndex == totalQuestions - 1) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next");
        }
    }
    
    /**
     * Create radio button options for the current question
     */
    private void createOptionsForQuestion(int questionId) {
        try {
            // Clear options panel
            optionsPanel.removeAll();
            
            // Create new button group
            optionsGroup = new ButtonGroup();
            
            // Get answers for this question from database
            List<Object[]> answers = quizService.getAnswersForQuestion(questionId);
            Collections.shuffle(answers);
            
            // Create radio buttons for each answer
            char optionLabel = 'A';  // Start with option A
            for (Object[] answer : answers) {
                String answerText = (String) answer[1];
                boolean isCorrect = (Boolean) answer[2];
                
                // Create a panel for each option
                JPanel optionPanel = new JPanel(new BorderLayout(10, 0));
                optionPanel.setBackground(UIStyleManager.WHITE);
                optionPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(UIStyleManager.SECONDARY_COLOR, 1),
                    BorderFactory.createEmptyBorder(8, 8, 8, 8)
                ));
            
                // Option letter label
                JLabel letterLabel = new JLabel(String.valueOf(optionLabel), SwingConstants.CENTER);
                letterLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
                letterLabel.setPreferredSize(new Dimension(30, 30));
                letterLabel.setOpaque(true);
                letterLabel.setBackground(UIStyleManager.PRIMARY_COLOR);
                letterLabel.setForeground(UIStyleManager.WHITE);
                
                // Create radio button
                JRadioButton radioButton = new JRadioButton(answerText);
                radioButton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                radioButton.setBackground(UIStyleManager.WHITE);
                
                // Store whether this option is correct
                radioButton.putClientProperty("correct", isCorrect);
                
                // Add components to the option panel
                optionPanel.add(letterLabel, BorderLayout.WEST);
                optionPanel.add(radioButton, BorderLayout.CENTER);
                
                // Make the whole panel clickable
                optionPanel.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mousePressed(java.awt.event.MouseEvent evt) {
                        radioButton.setSelected(true);
                    }
                    
                    public void mouseEntered(java.awt.event.MouseEvent evt) {
                        optionPanel.setBackground(new Color(245, 245, 250));
                    }
                    
                    public void mouseExited(java.awt.event.MouseEvent evt) {
                        optionPanel.setBackground(UIStyleManager.WHITE);
                    }
                });
                
                // Add to group and panel
                optionsGroup.add(radioButton);
                optionsPanel.add(optionPanel);
                
                // Increment the option label for the next answer
                optionLabel++;
            }
            
            // Add debug information if no answers found
            if (answers.isEmpty()) {
                JLabel noAnswersLabel = new JLabel("No answers found for this question");
                noAnswersLabel.setForeground(Color.RED);
                optionsPanel.add(noAnswersLabel);
            }
            
            // Force update
            optionsPanel.revalidate();
            optionsPanel.repaint();
            
        } catch (SQLException e) {
            showErrorMessage(this, "Error loading answers: " + e.getMessage(), "Database Error");
            e.printStackTrace();
            
            // Add error message to panel
            JLabel errorLabel = new JLabel("Error: " + e.getMessage());
            errorLabel.setForeground(Color.RED);
            optionsPanel.add(errorLabel);
        }
    }

    /**
     * Handle the next button click
     */
    private void handleNextButtonClick() {
        // Check if an option is selected
        boolean optionSelected = false;
        boolean answerCorrect = false;
        
        // Check all components in the options panel
        for (int i = 0; i < optionsPanel.getComponentCount(); i++) {
            Component comp = optionsPanel.getComponent(i);
            if (comp instanceof JPanel) {
                JPanel optionPanel = (JPanel) comp;
                // Find the radio button inside this panel
                for (Component innerComp : optionPanel.getComponents()) {
                    if (innerComp instanceof JRadioButton) {
                        JRadioButton radioButton = (JRadioButton) innerComp;
                        if (radioButton.isSelected()) {
                            optionSelected = true;
                            answerCorrect = (Boolean) radioButton.getClientProperty("correct");
                            break;
                        }
                    }
                }
            }
        }
        
        // If no option selected, show message
        if (!optionSelected) {
            showInfoMessage(this, "Please select an answer before continuing.", "Selection Required");
            return;
        }
        
        // Count correct answers
        if (answerCorrect) {
            correctAnswers++;
        }
        
        // Move to next question or finish
        currentQuestionIndex++;
        
        if (currentQuestionIndex < totalQuestions) {
            // Show next question
            showCurrentQuestion();
        } else {
            // Quiz finished, show results
            showQuizResults();
        }
    }
    
    /**
     * Show the quiz results
     */
    private void showQuizResults() {
        try {
            // Calculate score
            float scorePercentage = ((float) correctAnswers / totalQuestions) * 100;
            
            // Update result labels
            JLabel scoreValueLabel = (JLabel) quizResultPanel.getClientProperty("scoreValueLabel");
            JLabel correctLabel = (JLabel) quizResultPanel.getClientProperty("correctLabel");
            JLabel incorrectLabel = (JLabel) quizResultPanel.getClientProperty("incorrectLabel");
            
            scoreValueLabel.setText(String.format("%.1f%%", scorePercentage));
            correctLabel.setText("Correct: " + correctAnswers);
            incorrectLabel.setText("Incorrect: " + (totalQuestions - correctAnswers));
            
            // Save quiz result to database
            quizService.addQuizResult(currentQuizId, scorePercentage, new Date());
            
            // Show result card
            cardLayout.show(contentPanel, QUIZ_RESULT_CARD);
            
        } catch (SQLException e) {
            showErrorMessage(this, "Error saving quiz result: " + e.getMessage(), "Database Error");
            e.printStackTrace();
        }
    }
    
    // UIFeedback implementation
    
    @Override
    public void showErrorMessage(Component parentComponent, String message, String title) {
        JOptionPane.showMessageDialog(parentComponent, message, title, JOptionPane.ERROR_MESSAGE);
    }
    
    @Override
    public void showInfoMessage(Component parentComponent, String message, String title) {
        JOptionPane.showMessageDialog(parentComponent, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
}