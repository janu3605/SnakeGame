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
      f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
      f.addKeyListener(new CustomKeyListener());
      f.add(this);
      f.setVisible(true);
   }

   private void showballMove() {
      // b.move();
      repaint();
   }

   public void paintComponent(Graphics g) {
      super.paintComponent(g);
      Graphics2D g2 = (Graphics2D) g;
      g2.setColor(Color.RED);
      int tempX = (int) b.getX();
      int tempY = (int) b.getY();
      g2.fillRect(tempX, tempY, 5, 5);
   }

   class CustomKeyListener implements KeyListener {

      public void keyTyped(KeyEvent e) {
      }

      public void keyPressed(KeyEvent e) {
         if (e.getKeyCode() == KeyEvent.VK_S) {
            b.moveDown();
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_W) {
            b.moveUp();
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_A) {
            b.moveLeft();
            repaint();
         } else if (e.getKeyCode() == KeyEvent.VK_D) {
            b.moveRight();
            repaint();
         }
      }

      public void keyReleased(KeyEvent e) {
      }
   }
}