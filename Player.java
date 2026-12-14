import java.awt.Graphics;
import java.awt.Color;

public class Player {
  private int x, y, ogx,ogy;
  private int score;
  private int playerSize;
  private Color color = Color.WHITE;

  public Player(int x, int y) {
    this.x = x;
    this.y = y;
    ogx = x;
    ogy = y;
    this.score = 0;
    this.playerSize = 30;
  }

  public int getX(){
    return x;
  }
  public int getY(){
    return y;
  }
  public int getScore(){
    return score;
  }

  public void setColor(Color color){ this.color = color; }

  public void drawPlayer(Graphics g) {
    // Small arcade robot sprite, within the original 30x30 hitbox.
    g.setColor(new Color(20, 25, 40));
    g.fillRoundRect(x, y+2, 30, 28, 8, 8);
    g.setColor(color);
    g.fillRoundRect(x+3, y+3, 24, 22, 7, 7);
    g.fillRect(x+5, y+24, 7, 5);
    g.fillRect(x+18, y+24, 7, 5);
    g.fillRect(x+13, y, 4, 5);
    g.setColor(new Color(25, 35, 55));
    g.fillRoundRect(x+5, y+7, 20, 12, 5, 5);
    g.setColor(Color.WHITE);
    g.fillRect(x+9, y+10, 4, 5);
    g.fillRect(x+17, y+10, 4, 5);
    g.setColor(color.brighter());
    g.fillRect(x+10, y+21, 10, 2);
  }

  public void addScore(int score){
    this.score+=score;
  }
  
  public void ogPos(){
    x=ogx;
    y=ogy;
  }
  public void move(int dx, int dy) {
    x += dx;
    y += dy;

    // Screen boundaries
    if (x < 0) {
      x = 0;
    }
    if (x > 800 - playerSize) {
      x = 800 - playerSize;
    }
    if (y < 0) {
      y = 0;
    }
    if (y > 600 - playerSize) {
      y = 600 - playerSize;
    }
  }
}