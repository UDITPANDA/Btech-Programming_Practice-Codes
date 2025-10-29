import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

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