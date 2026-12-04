import java.awt.Graphics;
import java.awt.Color;

public class Player {
  private int x, y;
  private int score;
  // we can implement a feature that makes your hitbox smaller everytime
  private int playerSize;

  public Player(int x, int y) { // add more things too idk
    this.x = x;
    this.y = y;
    this.score = 0;
    this.playerSize = 30;
  }

  public void drawPlayer(Graphics g) {
    g.setColor(Color.WHITE);
    g.fillOval(x, y, playerSize, playerSize);
  }
}
