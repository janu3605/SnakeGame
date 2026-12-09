import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BallMove extends JPanel {
   Ball b = new Ball();

   public BallMove() {
      prepareGUI();
   }

   public static void main(String[] args) {
      BallMove ballMove = new BallMove();
      ballMove.showballMove();
   }

   private void prepareGUI() {
      JFrame f = new JFrame("Ball Controller");
      f.setSize(400, 400);
      f.addKeyListener(new CustomKeyListener());
      f.add(this);
      f.setFocusable(true);
      f.setLocationRelativeTo(null);
      f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
      f.setVisible(true);

   }

   private void showballMove() {
      // b.move();

      setBackground(Color.lightGray);
      repaint();
   }

   public void paintComponent(Graphics g) {
      super.paintComponent(g);
      Graphics2D g2 = (Graphics2D) g;
      g2.setColor(Color.RED);
      int tempX = (int) b.getX();
      int tempY = (int) b.getY();

      int size = b.getSize();
      int direction = b.getDirection();
      if (direction == 0) {
         for (int i = 0; i < size; i++) {
            g2.fillOval(tempX + (i * 3), tempY, 7, 7);
         }
      } else if (direction == 1) {
         for (int i = 0; i < size; i++) {
            g2.fillOval(tempX, tempY + (i * 3), 7, 7);
         }
      }
   }

   class CustomKeyListener implements KeyListener {

      public void keyTyped(KeyEvent e) {
      }

      public void keyPressed(KeyEvent e) {
         System.out.println(getWidth());
         System.out.println(getHeight());
         if (e.getKeyCode() == KeyEvent.VK_S) {
            if (400 > b.getY()) {
               b.moveDown();
            }
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_W) {
            if (0 < b.getY()) {
               b.moveUp();
            }
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_A) {
            if (0 < b.getX()) {
               b.moveLeft();
            }
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_D) {
            if (400 > b.getX()) {
               b.moveRight();
            }
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            b.addSize();
         }
      }

      public void keyReleased(KeyEvent e) {
      }
   }
}