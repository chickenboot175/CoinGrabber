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
    g.setColor(color);
    g.fillOval(x, y, playerSize, playerSize);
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