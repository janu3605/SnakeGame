import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.*;

public class ParticleWithTimer extends JPanel {
    private ArrayList<Particle> particle = new ArrayList<Particle>();
    Timer timer;
    boolean b;

    public ParticleWithTimer() {
        this.setPreferredSize(new Dimension(500, 500));

        particle.add(new Particle());
        timer = new Timer(50, new ActionListener() {
            // @Override
            public void actionPerformed(ActionEvent ae) {
                for (Particle p : particle) {
                    p.move();
                    repaint();
                }
            }
        });
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.RED);
        for (Particle p : particle) {
            double temp1 = p.getX();
            double temp2 = p.getY();
            int tempX = (int) temp1;
            int tempY = (int) temp2;
            g2.fillRect(tempX, tempY, 5, 5);
        }
    }

    public static void main(String[] args) {
        final JFrame f = new JFrame("ParticleField");
        final ParticleWithTimer bb = new ParticleWithTimer();
        f.setLayout(new FlowLayout());
        f.add(bb);
        f.pack();
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
