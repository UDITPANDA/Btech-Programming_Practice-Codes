import java.applet.Applet;
import java.awt.*;

public class SimpleApplet extends Applet {
    private String message = "";
    private int counter = 0;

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