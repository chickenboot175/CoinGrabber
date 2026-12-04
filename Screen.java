import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

public class Screen extends JPanel implements KeyListener {

  private Coin[] coins;
  private Player player1, player2;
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

    // instantiate coins
    coins = new Coin[100];

    for (int i = 0; i < coins.length; i++) {
      int x = (int)(Math.random() * 790);
      int y = (int)(Math.random() * 590);
      int speed = (int)(Math.random() * 4);
      int type = (int)(Math.pow(Math.random(), 1.0 / (level + 1)) * 3);

      coins[i] = new Coin(x, y, speed, type);
    }

    // instantiate players
    player1 = new Player(400, 50);
    player2 = new Player(400, 520);
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(800, 600);
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);

    if (level == 0) {
      // black bg
      g.setColor(Color.BLACK);
      g.fillRect(0, 0, 800, 600);

      // game title in super tuff font
      g.setColor(Color.YELLOW);
      g.setFont(new Font("Comic Sans MS", Font.BOLD, 42));
      g.drawString("COIN COLLECTOR", 209, 200);

      // user instructions
      g.setColor(Color.WHITE);
      g.setFont(new Font("Comic Sans MS", Font.PLAIN, 22));
      g.drawString("Click SPACEBAR to Start", 270, 270);

      g.setColor(Color.WHITE);
      g.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
      g.drawString("Grab all the coins around the map, and get more than "
                       + "your opponent!",
                   75, 320);

      g.setColor(Color.YELLOW);
      g.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
      g.drawString("Player 1: WASD", 330, 370);

      g.setColor(Color.YELLOW);
      g.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
      g.drawString("Player 2: Arrow Keys", 300, 420);

    } else if (time > 0) {
      // gameplay bg
      g.setColor(new Color(30, 30, 45));
      g.fillRect(0, 0, 800, 600);

      // draw players
      player1.drawPlayer(g);
      player2.drawPlayer(g);

      // HUD showcase
      g.setColor(Color.WHITE);
      g.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
      g.drawString("Level: " + level, 20, 30);
      g.drawString("Time: " + (time / 100), 690, 30);

    } else {
      // level complete after time is down
      g.setColor(Color.BLACK);
      g.fillRect(0, 0, 800, 600);

      // complete text
      g.setColor(Color.GREEN);
      g.setFont(new Font("Comic Sans MS", Font.BOLD, 36));
      g.drawString("Level " + level + " Complete!", 247, 250);

      // instruction
      g.setColor(Color.WHITE);
      g.setFont(new Font("Comic Sans MS", Font.PLAIN, 22));
      g.drawString("Click SPACEBAR for Level " + (level + 1), 256, 320);
    }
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
          player1.move(0, -3);
        }
        if (a) {
          player1.move(-3, 0);
        }
        if (s) {
          player1.move(0, 3);
        }
        if (d) {
          player1.move(3, 0);
        }

        // player 2 movement
        if (up) {
          player2.move(0, -3);
        }
        if (left) {
          player2.move(-3, 0);
        }
        if (right) {
          player2.move(3, 0);
        }
        if (down) {
          player2.move(0, 3);
        }
      }

      repaint();
    }
  }

  @Override
  public void keyPressed(KeyEvent e) {
    // spacebar starts next level
    if (e.getKeyCode() == 32) {
      if (time <= 0) {
        level += 1;
        time = 3000;
        repaint();
      }
    }

    // player 1
    if (e.getKeyCode() == 87) {
      w = true;
    }
    if (e.getKeyCode() == 65) {
      a = true;
    }
    if (e.getKeyCode() == 83) {
      s = true;
    }
    if (e.getKeyCode() == 68) {
      d = true;
    }

    // player 2
    if (e.getKeyCode() == 38) {
      up = true;
    }
    if (e.getKeyCode() == 37) {
      left = true;
    }
    if (e.getKeyCode() == 39) {
      right = true;
    }
    if (e.getKeyCode() == 40) {
      down = true;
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