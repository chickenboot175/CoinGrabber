import java.awt.Color;
import java.awt.Graphics;

public class Obstacle {
    private int x, y, size;
    public Obstacle(int x, int y, int size){
        this.x = x;
        this.y = y;
        this.size = size;
    }
    public void draw(Graphics g){
        g.setColor(Color.GRAY);
        g.fillRect(x, y, size, size);
    }
    public boolean collides(int px, int py){
        return px < x+size && px+30 > x && py < y+size && py+30 > y;
    }
}
