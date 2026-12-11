import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

public class Screen extends JPanel implements KeyListener {

  private CoinGrabber cg;
  private int level = 0;
  private int time = 0;

  // Player 1 keybinds
  private volatile boolean w, a, s, d;

  // Player 2 keybinds
  private volatile boolean up, left, right, down;

  public Screen() {
    setLayout(null);
    setFocusable(true);
    addKeyListener(this);
    cg = new CoinGrabber(level, time);

    
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(800, 600);
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    cg.drawEverything(g, level, time);

    
  }

  public void animate() {
    while (true) {
      try {
        Thread.sleep(10);
      } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
        return;
      }

      if (level > 0 && time > 0) {
        time--;

        // player 1 movement
        if (w) {
          cg.movement(1, 1);
        }
        if (a) {
          cg.movement(1, 2);
        }
        if (s) {
          cg.movement(1, 3);
        }
        if (d) {
          cg.movement(1, 4);
        }

        // player 2 movement
        if (up) {
          cg.movement(2, 1);
        }
        if (left) {
          cg.movement(2, 2);
        }
        if (right) {
          cg.movement(2, 3);
        }
        if (down) {
          cg.movement(2, 4);
        }
      }
      cg.coin_player_collision(level);
      repaint();
    }
  }

  @Override
  public void keyPressed(KeyEvent e) {
    // spacebar starts next level
    if (e.getKeyCode() == 32) {
      if (time <= 0 && level<3) {
        level += 1;
        time = 3000;
        cg.reset(level);
        repaint();
      }
    }

    // player 1
    if (e.getKeyCode() == 87) {//w
      w = true;
    }
    if (e.getKeyCode() == 65) {//a
      a = true;
    }
    if (e.getKeyCode() == 83) {//s
      s = true;
    }
    if (e.getKeyCode() == 68) {//d 
      d = true;
    }

    // player 2
    if (e.getKeyCode() == 38) {//up key
      up = true;
    }
    if (e.getKeyCode() == 37) {//left key
      left = true;
    }
    if (e.getKeyCode() == 39) {//right key
      right = true;
    }
    if (e.getKeyCode() == 40) {//down key
      down = true;
    }
    if (e.getKeyCode() == 57){//9
      time = 0;
      level+=1;
      cg.reset(level);
    }
  }

  @Override
  public void keyReleased(KeyEvent e) {
    // player 1
    if (e.getKeyCode() == 87) {
      w = false;
    }
    if (e.getKeyCode() == 65) {
      a = false;
    }
    if (e.getKeyCode() == 83) {
      s = false;
    }
    if (e.getKeyCode() == 68) {
      d = false;
    }

    // player 2
    if (e.getKeyCode() == 38) {
      up = false;
    }
    if (e.getKeyCode() == 37) {
      left = false;
    }
    if (e.getKeyCode() == 39) {
      right = false;
    }
    if (e.getKeyCode() == 40) {
      down = false;
    }
  }

  @Override
  public void keyTyped(KeyEvent e) {}
}