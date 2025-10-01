package cationary;

import java.awt.*;
import java.awt.event.*;
import java.util.function.IntConsumer;
import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 * Individual tile component for displaying a cat breed.
 */
@SuppressWarnings("serial")
public class BreedTile extends JPanel {
    
    private int breedId;
    private String breedName;
    private String origin;
    private IntConsumer selectAction;
    private JPanel pawPanel;
    
    /**
     * Creates a new BreedTile.
     * @param breedId The ID of the breed
     * @param breedName The name of the breed
     * @param origin The origin of the breed
     * @param selectAction Action to perform when the tile is selected
     */
    public BreedTile(int breedId, String breedName, String origin, IntConsumer selectAction) {
        super(new BorderLayout());
        this.breedId = breedId;
        this.breedName = breedName;
        this.origin = origin;
        this.selectAction = selectAction;
        
        initializeComponents();
    }
    
    /**
     * Initializes the tile components.
     */
    private void initializeComponents() {
        setBackground(UIStyleManager.WHITE);
        setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(12, 12, 12, 12)
        ));
        
        // Make the panel show a hand cursor on hover
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Add breed name
        JLabel nameLabel = new JLabel(breedName, SwingConstants.CENTER);
        nameLabel.setFont(UIStyleManager.SUBHEADER_FONT);
        nameLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        nameLabel.setBorder(new EmptyBorder(10, 10, 8, 10));
        add(nameLabel, BorderLayout.NORTH);
        
        // Add origin
        JLabel originLabel = new JLabel("Origin: " + origin, SwingConstants.CENTER);
        originLabel.setFont(UIStyleManager.TEXT_FONT);
        originLabel.setForeground(Color.DARK_GRAY);
        add(originLabel, BorderLayout.CENTER);
        
        // Add a small accent colored paw icon indicator at the bottom
        pawPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        pawPanel.setBackground(UIStyleManager.WHITE);
        JLabel pawLabel = new JLabel("🐾");
        pawLabel.setForeground(UIStyleManager.PRIMARY_COLOR);
        pawLabel.setFont(new Font("Dialog", Font.PLAIN, 16));
        pawPanel.add(pawLabel);
        add(pawPanel, BorderLayout.SOUTH);
        
        // Add mouse listeners
        addMouseListener();
    }
    
    /**
     * Adds mouse listeners to the tile.
     */
    private void addMouseListener() {
        MouseAdapter mouseAdapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectAction.accept(breedId);
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(new Color(240, 248, 255)); // Light blue tint
                pawPanel.setBackground(new Color(240, 248, 255));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(UIStyleManager.WHITE);
                pawPanel.setBackground(UIStyleManager.WHITE);
            }
        };
        
        addMouseListener(mouseAdapter);
    }
}