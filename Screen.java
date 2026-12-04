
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

  public Screen() {
    setLayout(null);
    setFocusable(true);
    addKeyListener(this);

    // instantiate raindrops
    coins = new Coin[100];

    for (int i = 0; i < coins.length; i++) {
      int x = (int)(Math.random() * 790);
      int y = (int)(Math.random() * 590);
      int speed = (int)(Math.random() * 4);
      int type = (int)(Math.pow(Math.random(), 1.0 / (level + 1)) * 3);

      coins[i] = new Coin(x, y, speed, type);
    }

    // instantiate players
    player1 = new Player(400, 50);  // top of screen
    player2 = new Player(400, 520); // bottom of screen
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
      g.drawString("COIN COLLECTOR", 209, 250);

      // user instructions
      g.setColor(Color.WHITE);
      g.setFont(new Font("Comic Sans MS", Font.PLAIN, 22));
      g.drawString("Click SPACEBAR to Start", 270, 320);
    } else if (time > 0) {

      // gameplay bg
      g.setColor(new Color(30, 30, 45));
      g.fillRect(0, 0, 800, 600);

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

  public void animate() { // switch ts to the coins random movemenet
    while (true) {
      try {
        Thread.sleep(10);
      } catch (InterruptedException ex) {
        Thread.currentThread().interrupt();
        return;
      }

      // decrease time constantly, since it is a time based game
      if (level > 0 && time > 0) {
        time--;
      }

      repaint();
    }
  }

  // spacebar toggles rain
  @Override
  public void keyPressed(KeyEvent e) {
    if (e.getKeyCode() == 32) { // spacebar(start)
      if (time <= 0) {
        level += 1;
        time = 3000;
        repaint();
      }
    }
    // player 1
    if (e.getKeyCode() == 87) { // W
    }
    if (e.getKeyCode() == 65) { // A
    }
    if (e.getKeyCode() == 83) { // S
    }
    if (e.getKeyCode() == 68) { // D
    }

    // player 2
    if (e.getKeyCode() == 38) { // Up
    }
    if (e.getKeyCode() == 37) { // Left
    }
    if (e.getKeyCode() == 39) { // Right
    }
    if (e.getKeyCode() == 40) { // Down
    }
  }

  @Override
  public void keyTyped(KeyEvent e) {}

  @Override
  public void keyReleased(KeyEvent e) {}
}
