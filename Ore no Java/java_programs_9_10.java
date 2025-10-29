// Program 9: Applet Structure and Event Handling

import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

/*
HTML file to run this applet (save as AppletDemo.html):
<html>
<head>
    <title>Java Applet Demo</title>
</head>
<body>
    <h1>Java Applet Demonstration</h1>
    <applet code="InteractiveApplet.class" width="600" height="400">
        Your browser does not support Java Applets.
    </applet>
</body>
</html>
*/

// Simple Applet demonstrating lifecycle methods
public class SimpleApplet extends Applet {
    private String message = "";
    private int counter = 0;
    
    // Applet lifecycle methods
    @Override
    public void init() {
        message = "Applet Initialized";
        setBackground(Color.LIGHT_GRAY);
        System.out.println("init() called");
    }
    
    @Override
    public void start() {
        message += " and Started";
        System.out.println("start() called");
    }
    
    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLUE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(message, 50, 50);
        g.drawString("Counter: " + counter, 50, 80);
        
        // Draw some shapes
        g.setColor(Color.RED);
        g.fillOval(50, 100, 100, 100);
        
        g.setColor(Color.GREEN);
        g.fillRect(200, 100, 100, 100);
        
        g.setColor(Color.MAGENTA);
        g.drawLine(50, 250, 300, 250);
        
        g.setColor(Color.BLACK);
        g.drawString("Click anywhere to increment counter", 50, 280);
    }
    
    @Override
    public void stop() {
        System.out.println("stop() called");
    }
    
    @Override
    public void destroy() {
        System.out.println("destroy() called");
    }
}

// Interactive Applet with Event Handling
public class InteractiveApplet extends Applet implements MouseListener, KeyListener, ActionListener {
    private String mouseMessage = "Mouse events will appear here";
    private String keyMessage = "Key events will appear here";
    private Button button1, button2, clearButton;
    private TextField textField;
    private int mouseX = 0, mouseY = 0;
    private Color backgroundColor = Color.WHITE;
    private boolean showCircle = false;
    
    @Override
    public void init() {
        setLayout(new FlowLayout());
        setBackground(backgroundColor);
        
        // Create and add components
        button1 = new Button("Change Background");
        button2 = new Button("Toggle Circle");
        clearButton = new Button("Clear Messages");
        textField = new TextField("Type here...", 20);
        
        add(button1);
        add(button2);
        add(clearButton);
        add(textField);
        
        // Add event listeners
        addMouseListener(this);
        addKeyListener(this);
        button1.addActionListener(this);
        button2.addActionListener(this);
        clearButton.addActionListener(this);
        textField.addKeyListener(this);
        
        // Request focus for key events
        setFocusable(true);
        requestFocus();
        
        System.out.println("Interactive Applet initialized");
    }
    
    @Override
    public void paint(Graphics g) {
        // Clear background
        g.setColor(backgroundColor);
        g.fillRect(0, 0, getWidth(), getHeight());
        
        // Draw messages
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("=== Java Applet Event Handling Demo ===", 10, 80);
        g.drawString(mouseMessage, 10, 110);
        g.drawString(keyMessage, 10, 130);
        g.drawString("Mouse Position: (" + mouseX + ", " + mouseY + ")", 10, 150);
        
        // Draw instructions
        g.setColor(Color.BLUE);
        g.drawString("Instructions:", 10, 180);
        g.drawString("• Click anywhere for mouse events", 10, 200);
        g.drawString("• Press keys for key events", 10, 220);
        g.drawString("• Use buttons to interact", 10, 240);
        g.drawString("• Type in text field", 10, 260);
        
        // Draw optional circle
        if (showCircle) {
            g.setColor(Color.RED);
            g.fillOval(mouseX - 25, mouseY - 25, 50, 50);
        }
        
        // Draw border
        g.setColor(Color.BLACK);
        g.drawRect(5, 75, getWidth() - 10, getHeight() - 80);
    }
    
    // MouseListener methods
    @Override
    public void mouseClicked(MouseEvent e) {
        mouseX = e.getX();
        mouseY = e.getY();
        mouseMessage = "Mouse clicked at (" + mouseX + ", " + mouseY + ")";
        repaint();
    }
    
    @Override
    public void mousePressed(MouseEvent e) {
        mouseMessage = "Mouse pressed at (" + e.getX() + ", " + e.getY() + ")";
        repaint();
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        mouseMessage = "Mouse released at (" + e.getX() + ", " + e.getY() + ")";
        repaint();
    }
    
    @Override
    public void mouseEntered(MouseEvent e) {
        mouseMessage = "Mouse entered the applet area";
        repaint();
    }
    
    @Override
    public void mouseExited(MouseEvent e) {
        mouseMessage = "Mouse exited the applet area";
        repaint();
    }
    
    // KeyListener methods
    @Override
    public void keyTyped(KeyEvent e) {
        keyMessage = "Key typed: '" + e.getKeyChar() + "'";
        repaint();
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        keyMessage = "Key pressed: " + KeyEvent.getKeyText(e.getKeyCode());
        repaint();
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        keyMessage = "Key released: " + KeyEvent.getKeyText(e.getKeyCode());
        repaint();
    }
    
    // ActionListener method
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        if (command.equals("Change Background")) {
            // Cycle through different background colors
            if (backgroundColor == Color.WHITE) {
                backgroundColor = Color.LIGHT_GRAY;
            } else if (backgroundColor == Color.LIGHT_GRAY) {
                backgroundColor = Color.CYAN;
            } else if (backgroundColor == Color.CYAN) {
                backgroundColor = Color.PINK;
            } else {
                backgroundColor = Color.WHITE;
            }
            setBackground(backgroundColor);
        } else if (command.equals("Toggle Circle")) {
            showCircle = !showCircle;
        } else if (command.equals("Clear Messages")) {
            mouseMessage = "Mouse events cleared";
            keyMessage = "Key events cleared";
        }
        
        repaint();
    }
    
    @Override
    public String getAppletInfo() {
        return "Interactive Applet Demo - Demonstrates event handling in Java Applets";
    }
}

// ================================================================

// Program 10: Layout Managers

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LayoutManagerDemo extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    public LayoutManagerDemo() {
        setTitle("Java Layout Managers Demonstration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        // Create main panel with CardLayout to switch between different layouts
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Create panels for different layout managers
        mainPanel.add(createFlowLayoutPanel(), "FlowLayout");
        mainPanel.add(createBorderLayoutPanel(), "BorderLayout");
        mainPanel.add(createGridLayoutPanel(), "GridLayout");
        mainPanel.add(createBoxLayoutPanel(), "BoxLayout");
        mainPanel.add(createGridBagLayoutPanel(), "GridBagLayout");
        mainPanel.add(createNullLayoutPanel(), "NullLayout");
        
        // Create navigation panel
        JPanel navigationPanel = createNavigationPanel();
        
        add(navigationPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
        
        setVisible(true);
    }
    
    private JPanel createNavigationPanel() {
        JPanel panel = new JPanel(new FlowLayout());
        panel.setBackground(Color.DARK_GRAY);
        
        String[] layouts = {"FlowLayout", "BorderLayout", "GridLayout", "BoxLayout", "GridBagLayout", "NullLayout"};
        
        for (String layout : layouts) {
            JButton button = new JButton(layout);
            button.setBackground(Color.LIGHT_GRAY);
            button.addActionListener(e -> cardLayout.show(mainPanel, layout));
            panel.add(button);
        }
        
        return panel;
    }
    
    // 1. FlowLayout Demo
    private JPanel createFlowLayoutPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        panel.setBackground(Color.LIGHT_GRAY);
        
        JLabel title = new JLabel("FlowLayout - Components flow from left to right");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title);
        
        // Add various components
        for (int i = 1; i <= 8; i++) {
            JButton button = new JButton("Button " + i);
            button.setPreferredSize(new Dimension(100, 30));
            panel.add(button);
        }
        
        JTextField textField = new JTextField("Text Field", 15);
        panel.add(textField);
        
        JCheckBox checkBox = new JCheckBox("Check Box");
        panel.add(checkBox);
        
        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Option 1", "Option 2", "Option 3"});
        panel.add(comboBox);
        
        return panel;
    }
    
    // 2. BorderLayout Demo
    private JPanel createBorderLayoutPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        
        // Create components for each region
        JLabel northLabel = new JLabel("NORTH - Top area", JLabel.CENTER);
        northLabel.setBackground(Color.RED);
        northLabel.setOpaque(true);
        northLabel.setPreferredSize(new Dimension(0, 50));
        
        JLabel southLabel = new JLabel("SOUTH - Bottom area", JLabel.CENTER);
        southLabel.setBackground(Color.BLUE);
        southLabel.setForeground(Color.WHITE);
        southLabel.setOpaque(true);
        southLabel.setPreferredSize(new Dimension(0, 50));
        
        JLabel eastLabel = new JLabel("<html>EAST<br>Right<br>Side</html>", JLabel.CENTER);
        eastLabel.setBackground(Color.GREEN);
        eastLabel.setOpaque(true);
        eastLabel.setPreferredSize(new Dimension(100, 0));
        
        JLabel westLabel = new JLabel("<html>WEST<br>Left<br>Side</html>", JLabel.CENTER);
        westLabel.setBackground(Color.YELLOW);
        westLabel.setOpaque(true);
        westLabel.setPreferredSize(new Dimension(100, 0));
        
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(Color.CYAN);
        centerPanel.add(new JLabel("CENTER - Main content area"));
        centerPanel.add(new JButton("Center Button"));
        centerPanel.add(new JTextArea("This is the center area\nwhich takes remaining space", 5, 20));
        
        panel.add(northLabel, BorderLayout.NORTH);
        panel.add(southLabel, BorderLayout.SOUTH);
        panel.add(eastLabel, BorderLayout.EAST);
        panel.add(westLabel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    // 3. GridLayout Demo
    private JPanel createGridLayoutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel title = new JLabel("GridLayout - Components arranged in rows and columns", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title, BorderLayout.NORTH);
        
        // Create a calculator-like grid
        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };
        
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.setPreferredSize(new Dimension(60, 60));
            if (text.matches("[0-9.]")) {
                button.setBackground(Color.LIGHT_GRAY);
            } else {
                button.setBackground(Color.ORANGE);
            }
            gridPanel.add(button);
        }
        
        panel.add(gridPanel, BorderLayout.CENTER);
        
        JLabel info = new JLabel("GridLayout(4, 4, 5, 5) - 4 rows, 4 columns, 5px gaps", JLabel.CENTER);
        panel.add(info, BorderLayout.SOUTH);
        
        return panel;
    }
    
    // 4. BoxLayout Demo
    private JPanel createBoxLayoutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel title = new JLabel("BoxLayout - Components arranged in a single row or column", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title, BorderLayout.NORTH);
        
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.X_AXIS));
        mainContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Vertical BoxLayout panel
        JPanel verticalPanel = new JPanel();
        verticalPanel.setLayout(new BoxLayout(verticalPanel, BoxLayout.Y_AXIS));
        verticalPanel.setBorder(BorderFactory.createTitledBorder("Vertical BoxLayout"));
        verticalPanel.setBackground(Color.LIGHT_GRAY);
        
        for (int i = 1; i <= 5; i++) {
            JButton button = new JButton("V-Button " + i);
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            verticalPanel.add(button);
            verticalPanel.add(Box.createVerticalStrut(10)); // Add spacing
        }
        
        // Horizontal BoxLayout panel
        JPanel horizontalPanel = new JPanel();
        horizontalPanel.setLayout(new BoxLayout(horizontalPanel, BoxLayout.X_AXIS));
        horizontalPanel.setBorder(BorderFactory.createTitledBorder("Horizontal BoxLayout"));
        horizontalPanel.setBackground(Color.PINK);
        
        for (int i = 1; i <= 5; i++) {
            JButton button = new JButton("H-" + i);
            horizontalPanel.add(button);
            if (i < 5) horizontalPanel.add(Box.createHorizontalStrut(10)); // Add spacing
        }
        
        mainContent.add(verticalPanel);
        mainContent.add(Box.createHorizontalStrut(20));
        mainContent.add(horizontalPanel);
        
        panel.add(mainContent, BorderLayout.CENTER);
        
        return panel;
    }
    
    // 5. GridBagLayout Demo
    private JPanel createGridBagLayoutPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        
        JLabel title = new JLabel("GridBagLayout - Most flexible layout manager", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(title, BorderLayout.NORTH);
        
        JPanel gridBagPanel = new JPanel(new GridBagLayout());
        gridBagPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        
        // Form-like layout
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Name label and field
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        gridBagPanel.add(new JLabel("Name:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gridBagPanel.add(new JTextField(20), gbc);
        
        // Email label and field
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        gridBagPanel.add(new JLabel("Email:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gridBagPanel.add(new JTextField(20), gbc);
        
        // Comments label and area
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTHWEST;
        gridBagPanel.add(new JLabel("Comments:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        JScrollPane scrollPane = new JScrollPane(new JTextArea(5, 20));
        gridBagPanel.add(scrollPane, gbc);
        
        // Buttons spanning multiple columns
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0.0;
        gbc.weighty = 0.0;
        gbc.anchor = GridBagConstraints.CENTER;
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(new JButton("Submit"));
        buttonPanel.add(new JButton("Clear"));
        buttonPanel.add(new JButton("Cancel"));
        gridBagPanel.add(buttonPanel, gbc);
        
        panel.add(gridBagPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    // 6. Null Layout (Absolute Positioning) Demo
    private JPanel createNullLayoutPanel() {
        JPanel panel = new JPanel(null); // Null layout
        panel.setBackground(Color.WHITE);
        
        JLabel title = new JLabel("Null Layout - Absolute positioning (not recommended)");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setBounds(10, 10, 500, 30);
        panel.add(title);
        
        // Manually position components
        JButton button1 = new JButton("Button at (50, 60)");
        button1.setBounds(50, 60, 150, 30);
        panel.add(button1);
        
        JButton button2 = new JButton("Button at (250, 60)");
        button2.setBounds(250, 60, 150, 30);
        panel.add(button2);
        
        JTextField textField = new JTextField("Text field at (50, 120)");
        textField.setBounds(50, 120, 200, 25);
        panel.add(textField);
        
        JCheckBox checkBox = new JCheckBox("Checkbox at (300, 120)");
        checkBox.setBounds(300, 120, 200, 25);
        panel.add(checkBox);
        
        JTextArea textArea = new JTextArea("Text area at (50, 170)\nSecond line\nThird line");
        textArea.setBounds(50, 170, 300, 100);
        textArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        panel.add(textArea);
        
        JLabel warning = new JLabel("<html><b>Warning:</b> Null layout is not recommended<br>because it doesn't adapt to different screen sizes</html>");
        warning.setBounds(50, 300, 400, 50);
        warning.setForeground(Color.RED);
        panel.add(warning);
        
        return panel;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new LayoutManagerDemo();
        });
    }
}

// Standalone Layout Manager Examples
class LayoutExamples {
    public static void main(String[] args) {
        System.out.println("=== LAYOUT MANAGER CONCEPTS ===\n");
        
        System.out.println("1. FlowLayout:");
        System.out.println("   - Default layout for JPanel");
        System.out.println("   - Components flow left to right, top to bottom");
        System.out.println("   - Good for toolbars and simple forms");
        System.out.println();
        
        System.out.println("2. BorderLayout:");
        System.out.println("   - Default layout for JFrame");
        System.out.println("   - Five regions: NORTH, SOUTH, EAST, WEST, CENTER");
        System.out.println("   - Good for main application windows");
        System.out.println();
        
        System.out.println("3. GridLayout:");
        System.out.println("   - Components arranged in rows and columns");
        System.out.println("   - All components have same size");
        System.out.println("   - Good for calculators, calendars");
        System.out.println();
        
        System.out.println("4. BoxLayout:");
        System.out.println("   - Single row or column arrangement");
        System.out.println("   - Components can have different sizes");
        System.out.println("   - Good for toolbars and lists");
        System.out.println();
        
        System.out.println("5. GridBagLayout:");
        System.out.println("   - Most flexible layout manager");
        System.out.println("   - Components can span multiple rows/columns");
        System.out.println("   - Complex but powerful for forms");
        System.out.println();
        
        System.out.println("6. CardLayout:");
        System.out.println("   - Shows one component at a time");
        System.out.println("   - Good for wizards and tabbed interfaces");
        System.out.println();
        
        System.out.println("7. Null Layout:");
        System.out.println("   - Absolute positioning");
        System.out.println("   - Not recommended for cross-platform apps");
        System.out.println("   - Use only when necessary");
    }
}