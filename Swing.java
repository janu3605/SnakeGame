import java.util.*;
import java.io.*;
import javax.swing.*;
import java.awt.*;

public class Swing {
    public static void main(String[] args) {
        JFrame frame = new JFrame();

        frame.setTitle("Snake Game Window");

        JButton button = new JButton("OK");
        JButton button1 = new JButton("Submit");
        JButton button2 = new JButton("Cancel");

        testPanel panel = new testPanel();

        panel.add(button, BorderLayout.CENTER);
        panel.add(button1, BorderLayout.CENTER);
        panel.add(button2, BorderLayout.CENTER);


        frame.setSize(400, 400);
        frame.add(panel);
        frame.pack();
        frame.setVisible(true);
        frame.setBackground(Color.darkGray);
        panel.update(null);
        frame.repaint();
        // frame.paint(g);
        frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}

class testPanel extends JPanel {
    public void paint(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(50, 50, 100, 100);
        g.drawLine(100, 100, 200, 200);
        g.drawString("Hello", 200, 50);
    }

    public testPanel() {
        setPreferredSize(new Dimension(400, 400));
        setBackground(Color.DARK_GRAY);
    }
}
