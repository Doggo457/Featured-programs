package cationary;

import java.awt.Component;

/**
 * Interface for providing UI feedback to the user.
 */
public interface UIFeedback {
    /**
     * Displays an error message dialog.
     */
    void showErrorMessage(Component parentComponent, String message, String title);
    
    /**
     * Displays an information message dialog.
     */
    void showInfoMessage(Component parentComponent, String message, String title);
}