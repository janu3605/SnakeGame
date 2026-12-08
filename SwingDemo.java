import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class SwingDemo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("Swing Paint Demo");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // frame.setBackground(Color.GREEN);
        frame.add(new Mypanel());

        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
    }
}

class Mypanel extends JPanel {
    int s = 0;

    public Mypanel() {
        setBorder(BorderFactory.createLineBorder(Color.black));
    }

    public Dimension getPreferredSize() {
        return new Dimension(250, 200);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        // g.drawRoundRect(120, 100, 20, 20, 45, 20);
        int x = 20;
        int y = 20;
        while (x < 200 & y < 200) {
            g.drawLine(x, 20, x, 180);
            g.drawLine(20, y, 180, y);
            x += 20;
            y += 20;
        }
        Font myFont = new Font("Courier New", Font.BOLD, 17);
        g.setFont(myFont);
        g.drawString("Score 0", 10, 15);
        setBackground(Color.LIGHT_GRAY);
    }

    public void DynamicGraphics() {
        Timer timer = new Timer(100, e -> repaint());
        timer.start();
    }

    public void MovingCircle(Graphics g) {
        super.paintComponent(g);
        g.fillOval(s, 100, 10, 10);
        s += 5;
        if (s > getWidth())
            s = 0;
        repaint();
    }
}
