import java.awt.Color;
import java.awt.Graphics;

public class Obstacle {
  private int x, y, size;
  public Obstacle(int x, int y, int size) {
    this.x = x;
    this.y = y;
    this.size = size;
  }
  public void draw(Graphics g) {
    g.setColor(new Color(45, 47, 54));
    g.fillRect(x, y, size, size);

    g.setColor(Color.RED);
    for (int i = size / 3; i <= size - (size / 3) - 4; i++) {
      g.fillRect(x + i, y + i, 4, 4);
      g.fillRect(x + size - 4 - i, y + i, 4, 4);
    }
  }
  public boolean collides(int px, int py) { return collides(px, py, 30); }
  public boolean collides(double px, double py, int width) {
    return px < x + size && px + width > x && py < y + size && py + width > y;
  }
}
