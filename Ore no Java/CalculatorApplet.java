// CalculatorApplet.java
import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApplet extends Applet implements ActionListener {
    // Display components
    private TextField display;
    private Label statusLabel;
    
    // Calculator state
    private double firstNumber = 0;
    private double secondNumber = 0;
    private String operator = "";
    private boolean isNewNumber = true;
    private String currentInput = "0";
    
    // Button arrays for easy creation
    private String[] buttonLabels = {
        "C", "CE", "±", "√",
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "0", ".", "=", "+"
    };
    
    private Button[] buttons = new Button[20];
    
    @Override
    public void init() {
        setSize(320, 450);
        setBackground(new Color(240, 240, 240));
        setLayout(new BorderLayout(5, 5));
        
        // Create and setup display panel
        Panel displayPanel = createDisplayPanel();
        add(displayPanel, BorderLayout.NORTH);
        
        // Create and setup button panel
        Panel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.CENTER);
        
        // Create status panel
        Panel statusPanel = createStatusPanel();
        add(statusPanel, BorderLayout.SOUTH);
        
        // Initialize display
        updateDisplay();
        
        System.out.println("Calculator Applet initialized successfully");
    }
    
    private Panel createDisplayPanel() {
        Panel panel = new Panel(new BorderLayout(5, 5));
        panel.setBackground(Color.DARK_GRAY);
        
        // Main display
        display = new TextField(currentInput, 15);
        display.setEditable(false);
        display.setFont(new Font("Monospaced", Font.BOLD, 20));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.GREEN);
        display.setCaretPosition(display.getText().length());
        
        // Add padding around display
        Panel displayWrapper = new Panel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        displayWrapper.setBackground(Color.DARK_GRAY);
        displayWrapper.add(display);
        
        panel.add(displayWrapper, BorderLayout.CENTER);
        
        return panel;
    }
    
    private Panel createButtonPanel() {
        Panel panel = new Panel(new GridLayout(5, 4, 3, 3));
        panel.setBackground(Color.GRAY);
        
        for (int i = 0; i < buttonLabels.length; i++) {
            buttons[i] = new Button(buttonLabels[i]);
            buttons[i].setFont(new Font("Arial", Font.BOLD, 16));
            buttons[i].addActionListener(this);
            
            // Color coding for different button types
            String label = buttonLabels[i];
            if (isOperator(label)) {
                buttons[i].setBackground(new Color(255, 165, 0)); // Orange for operators
                buttons[i].setForeground(Color.WHITE);
            } else if (isFunction(label)) {
                buttons[i].setBackground(new Color(70, 130, 180)); // Steel blue for functions
                buttons[i].setForeground(Color.WHITE);
            } else if (label.equals("=")) {
                buttons[i].setBackground(new Color(220, 20, 60)); // Crimson for equals
                buttons[i].setForeground(Color.WHITE);
            } else {
                buttons[i].setBackground(Color.LIGHT_GRAY); // Light gray for numbers
                buttons[i].setForeground(Color.BLACK);
            }
            
            panel.add(buttons[i]);
        }
        
        return panel;
    }
    
    private Panel createStatusPanel() {
        Panel panel = new Panel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(Color.LIGHT_GRAY);
        
        statusLabel = new Label("Ready");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        statusLabel.setForeground(Color.BLUE);
        
        panel.add(new Label("Status: "));
        panel.add(statusLabel);
        
        return panel;
    }
    
    private boolean isOperator(String str) {
        return str.equals("+") || str.equals("-") || str.equals("*") || str.equals("/");
    }
    
    private boolean isFunction(String str) {
        return str.equals("C") || str.equals("CE") || str.equals("±") || str.equals("√");
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        
        try {
            if (command.matches("[0-9]")) {
                handleNumber(command);
            } else if (command.equals(".")) {
                handleDecimal();
            } else if (isOperator(command)) {
                handleOperator(command);
            } else if (command.equals("=")) {
                handleEquals();
            } else if (command.equals("C")) {
                handleClear();
            } else if (command.equals("CE")) {
                handleClearEntry();
            } else if (command.equals("±")) {
                handlePlusMinus();
            } else if (command.equals("√")) {
                handleSquareRoot();
            }
            
            updateDisplay();
            
        } catch (Exception ex) {
            currentInput = "Error";
            statusLabel.setText("Error: " + ex.getMessage());
            updateDisplay();
        }
    }
    
    private void handleNumber(String number) {
        if (isNewNumber) {
            currentInput = number;
            isNewNumber = false;
        } else {
            if (currentInput.equals("0")) {
                currentInput = number;
            } else if (currentInput.length() < 15) { // Limit display length
                currentInput += number;
            }
        }
        statusLabel.setText("Entering number: " + currentInput);
    }
    
    private void handleDecimal() {
        if (isNewNumber) {
            currentInput = "0.";
            isNewNumber = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        statusLabel.setText("Adding decimal point");
    }
    
    private void handleOperator(String op) {
        if (!operator.isEmpty() && !isNewNumber) {
            handleEquals(); // Perform pending calculation
        }
        
        firstNumber = Double.parseDouble(currentInput);
        operator = op;
        isNewNumber = true;
        statusLabel.setText("Operation: " + getOperatorName(op));
    }
    
    private void handleEquals() {
        if (operator.isEmpty()) return;
        
        secondNumber = Double.parseDouble(currentInput);
        double result = 0;
        
        switch (operator) {
            case "+":
                result = firstNumber + secondNumber;
                break;
            case "-":
                result = firstNumber - secondNumber;
                break;
            case "*":
                result = firstNumber * secondNumber;
                break;
            case "/":
                if (secondNumber == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                result = firstNumber / secondNumber;
                break;
        }
        
        currentInput = formatResult(result);
        operator = "";
        isNewNumber = true;
        statusLabel.setText("Result: " + firstNumber + " " + operator + " " + secondNumber + " = " + result);
    }
    
    private void handleClear() {
        currentInput = "0";
        firstNumber = 0;
        secondNumber = 0;
        operator = "";
        isNewNumber = true;
        statusLabel.setText("Calculator cleared");
    }
    
    private void handleClearEntry() {
        currentInput = "0";
        isNewNumber = true;
        statusLabel.setText("Entry cleared");
    }
    
    private void handlePlusMinus() {
        double value = Double.parseDouble(currentInput);
        value = -value;
        currentInput = formatResult(value);
        statusLabel.setText("Changed sign");
    }
    
    private void handleSquareRoot() {
        double value = Double.parseDouble(currentInput);
        if (value < 0) {
            throw new ArithmeticException("Square root of negative number");
        }
        value = Math.sqrt(value);
        currentInput = formatResult(value);
        isNewNumber = true;
        statusLabel.setText("Square root calculated");
    }
    
    private String formatResult(double result) {
        // Format the result to avoid unnecessary decimal places
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.format("%.10g", result);
        }
    }
    
    private String getOperatorName(String op) {
        switch (op) {
            case "+": return "Addition";
            case "-": return "Subtraction";
            case "*": return "Multiplication";
            case "/": return "Division";
            default: return "Unknown";
        }
    }
    
    private void updateDisplay() {
        display.setText(currentInput);
        display.setCaretPosition(display.getText().length());
    }
    
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        
        // Draw a border around the applet
        g.setColor(Color.DARK_GRAY);
        g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
        g.drawRect(1, 1, getWidth() - 3, getHeight() - 3);
    }
    
    @Override
    public String getAppletInfo() {
        return "Calculator Applet v1.0 - A fully functional calculator with basic operations";
    }
    
    @Override
    public String[][] getParameterInfo() {
        return new String[][] {
            {"bgcolor", "color", "Background color of the calculator"},
            {"fgcolor", "color", "Foreground color of the calculator"}
        };
    }
}

// ================================================================
// HTML FILE - Save as "calculator.html"
/*
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Java Calculator Applet</title>
    <link rel="stylesheet" href="calculator.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Java Calculator Applet</h1>
            <p>A fully functional calculator built with Java Applet technology</p>
        </header>
        
        <main>
            <div class="applet-container">
                <div class="applet-wrapper">
                    <applet code="CalculatorApplet.class" 
                            width="320" 
                            height="450"
                            name="calculator">
                        <param name="bgcolor" value="#f0f0f0">
                        <param name="fgcolor" value="#000000">
                        
                        <!-- Fallback content for browsers that don't support Java -->
                        <div class="no-java">
                            <h3>Java Applet Not Supported</h3>
                            <p>Your browser doesn't support Java applets. To run this calculator:</p>
                            <ol>
                                <li>Compile the Java file: <code>javac CalculatorApplet.java</code></li>
                                <li>Use AppletViewer: <code>appletviewer calculator.html</code></li>
                            </ol>
                        </div>
                    </applet>
                </div>
                
                <div class="instructions">
                    <h3>How to Use</h3>
                    <ul>
                        <li><strong>Numbers (0-9):</strong> Click to enter numbers</li>
                        <li><strong>Operators (+, -, *, /):</strong> Perform basic arithmetic</li>
                        <li><strong>Equals (=):</strong> Calculate the result</li>
                        <li><strong>Clear (C):</strong> Reset the calculator</li>
                        <li><strong>Clear Entry (CE):</strong> Clear current input</li>
                        <li><strong>Plus/Minus (±):</strong> Change sign of current number</li>
                        <li><strong>Square Root (√):</strong> Calculate square root</li>
                        <li><strong>Decimal (.):</strong> Add decimal point</li>
                    </ul>
                </div>
            </div>
            
            <div class="features">
                <h3>Features</h3>
                <div class="feature-grid">
                    <div class="feature">
                        <h4>Basic Operations</h4>
                        <p>Addition, Subtraction, Multiplication, Division</p>
                    </div>
                    <div class="feature">
                        <h4>Advanced Functions</h4>
                        <p>Square root, Sign change, Decimal support</p>
                    </div>
                    <div class="feature">
                        <h4>Error Handling</h4>
                        <p>Division by zero protection, Input validation</p>
                    </div>
                    <div class="feature">
                        <h4>User Interface</h4>
                        <p>Color-coded buttons, Status display, Visual feedback</p>
                    </div>
                </div>
            </div>
        </main>
        
        <footer>
            <p>To run this applet, use: <code>appletviewer calculator.html</code></p>
            <p>Make sure CalculatorApplet.class is in the same directory</p>
        </footer>
    </div>
</body>
</html>
*/

// ================================================================
// CSS FILE - Save as "calculator.css"
/*
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
}

body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    line-height: 1.6;
    color: #333;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    min-height: 100vh;
}

.container {
    max-width: 1200px;
    margin: 0 auto;
    padding: 20px;
}

header {
    text-align: center;
    margin-bottom: 30px;
    color: white;
}

header h1 {
    font-size: 2.5em;
    margin-bottom: 10px;
    text-shadow: 2px 2px 4px rgba(0,0,0,0.3);
}

header p {
    font-size: 1.2em;
    opacity: 0.9;
}

main {
    background: white;
    border-radius: 15px;
    padding: 30px;
    box-shadow: 0 10px 30px rgba(0,0,0,0.2);
    margin-bottom: 20px;
}

.applet-container {
    display: grid;
    grid-template-columns: 1fr 1fr;
    gap: 40px;
    align-items: start;
}

.applet-wrapper {
    display: flex;
    justify-content: center;
    align-items: center;
    background: #f8f9fa;
    border-radius: 10px;
    padding: 20px;
    box-shadow: inset 0 2px 5px rgba(0,0,0,0.1);
}

.no-java {
    background: #fff3cd;
    border: 1px solid #ffeaa7;
    border-radius: 8px;
    padding: 20px;
    text-align: center;
    width: 320px;
    height: 450px;
    display: flex;
    flex-direction: column;
    justify-content: center;
}

.no-java h3 {
    color: #856404;
    margin-bottom: 15px;
}

.no-java p {
    color: #856404;
    margin-bottom: 15px;
}

.no-java ol {
    text-align: left;
    color: #856404;
}

.no-java code {
    background: #f8f9fa;
    padding: 2px 5px;
    border-radius: 3px;
    font-family: 'Courier New', monospace;
}

.instructions {
    background: #f8f9fa;
    border-radius: 10px;
    padding: 25px;
}

.instructions h3 {
    color: #495057;
    margin-bottom: 20px;
    font-size: 1.5em;
    border-bottom: 2px solid #007bff;
    padding-bottom: 10px;
}

.instructions ul {
    list-style: none;
}

.instructions li {
    margin-bottom: 12px;
    padding: 8px 0;
    border-bottom: 1px solid #e9ecef;
}

.instructions li:last-child {
    border-bottom: none;
}

.instructions strong {
    color: #007bff;
    font-weight: 600;
}

.features {
    margin-top: 40px;
}

.features h3 {
    text-align: center;
    color: #495057;
    margin-bottom: 30px;
    font-size: 2em;
}

.feature-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
    gap: 25px;
}

.feature {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
    padding: 25px;
    border-radius: 10px;
    text-align: center;
    transition: transform 0.3s ease;
}

.feature:hover {
    transform: translateY(-5px);
}

.feature h4 {
    font-size: 1.3em;
    margin-bottom: 15px;
}

.feature p {
    opacity: 0.9;
}

footer {
    background: rgba(255,255,255,0.1);
    color: white;
    text-align: center;
    padding: 20px;
    border-radius: 10px;
    backdrop-filter: blur(10px);
}

footer code {
    background: rgba(255,255,255,0.2);
    padding: 5px 10px;
    border-radius: 5px;
    font-family: 'Courier New', monospace;
}

@media (max-width: 768px) {
    .applet-container {
        grid-template-columns: 1fr;
        gap: 20px;
    }
    
    .container {
        padding: 10px;
    }
    
    header h1 {
        font-size: 2em;
    }
    
    main {
        padding: 20px;
    }
    
    .feature-grid {
        grid-template-columns: 1fr;
    }
}

@media (max-width: 480px) {
    .applet-wrapper {
        padding: 10px;
    }
    
    .no-java {
        width: 280px;
        height: 400px;
    }
}
*/