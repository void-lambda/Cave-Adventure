
import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class Main {

    private static Events gameEvents;

    public static Button Move1Btn = new Button();
    public static Button Move2Btn = new Button();
    public static Button Move3Btn = new Button();
    public static Button StepsBtn = new Button("Steps: 0");

    private static JLabel storyLabel;

    private static int currentStep = 0;
    private static final int MAX_STEPS = 32;
    

    public static void main(String[] args) {
        gameEvents = new Events();
        SwingUtilities.invokeLater(() -> {
            createWindow();
            generateNewTurn(Move1Btn, Move2Btn, Move3Btn);
        });
    }

    public static void createWindow() {

        // Basic Window Parameters
        JFrame window = new JFrame("Cave Game");
        window.setSize(1200, 900);
        window.setResizable(false);
        window.getContentPane().setBackground(Color.BLACK);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        window.setLayout(new BorderLayout());  // !!!

        // Top Bar
        createTopBar(window);

        // Main Text
        createCenterText(window);

        // Bottom Menu
        createBottomMenu(window);

        // Music
        Player.startMusic();

        // Final
        window.setVisible(true);
    }

    private static void createCenterText(JFrame window) {
        storyLabel = new JLabel("", SwingConstants.CENTER);
        storyLabel.setForeground(Color.WHITE);
        storyLabel.setFont(new Font("Courier New", Font.PLAIN, 24));
        storyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.BLACK);

        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(storyLabel);
        centerPanel.add(Box.createVerticalGlue());

        window.add(centerPanel, BorderLayout.CENTER);

    }

    public static void createTopBar(JFrame window) {

        // Top Bar Body
        JMenuBar menuBar = new JMenuBar();
        window.setJMenuBar(menuBar);

        // Top Bar Menu "Settings"
        JMenu menuSettings = new JMenu("Settings");
        JMenu menuInventory = new JMenu("Inventory");

        // Items in Settings
        JMenuItem iSave = new JMenuItem("Save");
        iSave.addActionListener(e -> {System.out.println("save");});

        JMenuItem iLoad = new JMenuItem("Load");
        iLoad.addActionListener(e -> {System.out.println("load");});

        JMenuItem iPreferences = new JMenuItem("Preferences");
        iPreferences.addActionListener(e -> {System.out.println("preferences");});

        JMenuItem iExit = new JMenuItem("Exit");
        iPreferences.addActionListener(e -> System.exit(0));

        // Packing Items to the Menu
        menuSettings.add(iLoad);
        menuSettings.add(iSave);
        menuSettings.add(iPreferences);
        menuSettings.add(iExit);
        
        // Adding Menu to the Top Bar
        menuBar.add(menuSettings);
        menuBar.add(menuInventory);
    }


    public static void createBottomMenu(JFrame window) {

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Color.BLACK);
        bottomPanel.setForeground(Color.WHITE);
        bottomPanel.setLayout(new java.awt.GridLayout(1, 5));

        Button HPBtn = new Button("HP");
        StepsBtn.setLabel("Steps: 0");

        Move1Btn.addActionListener(e -> handleAction(1));
        Move2Btn.addActionListener(e -> handleAction(2));
        Move3Btn.addActionListener(e -> handleAction(3));

        bottomPanel.add(HPBtn);
        bottomPanel.add(Move1Btn);
        bottomPanel.add(Move2Btn);
        bottomPanel.add(Move3Btn);
        bottomPanel.add(StepsBtn);

        window.add(bottomPanel, BorderLayout.SOUTH);
        
    }

    private static void handleAction(int actionNumber) {
        if (currentStep >= MAX_STEPS) {
            storyLabel.setText("You have escaped the cave!");
            return;
        }

        System.out.println("Player Chose Action: " + actionNumber);

        currentStep++;
        StepsBtn.setLabel("Steps: " + currentStep);
        generateNewTurn(Move1Btn, Move2Btn, Move3Btn);
    }

    private static void generateNewTurn(Button Move1Btn, Button Move2Btn, Button Move3Btn) {
        
        Event currentEvent = gameEvents.getRandomEvent();

        if (currentEvent != null) {

            System.out.println("Event Succsess");

            storyLabel.setText(currentEvent.getDescription());

            Move1Btn.setLabel(currentEvent.getAction1());
            Move2Btn.setLabel(currentEvent.getAction2());
            Move3Btn.setLabel(currentEvent.getAction3());
        }
    }
}
