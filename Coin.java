import java.awt.Graphics;
import java.awt.Color;

public class Coin {
    private double x,y; //starting pos
    private double speed, direction;
    private int type; //which color value and that stuff
    private double x_vector, y_vector;
    private boolean touched;

    public Coin(double x, double y, double speed, int type, int direction ){
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.type = type;
        this.direction = direction;
        touched = false;
        x_vector = speed * Math.cos(direction);
        y_vector = speed * Math.sin(direction);

    }
    public double getX(){
    return x;
    }
    public double getY(){
        return y;
    }
    public void getTouched(){
        touched = !touched;
    }
    public boolean touchedBool(){
        return touched;
    }
    public int getType(){
        return type;
    }

    public boolean checkCollision(double playerX, double playerY) {
        return playerX < x + 8 &&
            playerX + 30 > x &&
            playerY < y + 8 &&
            playerY + 30 > y;
    }

    public void move(){
        if(x+8+x_vector>=798 || x+x_vector<=8){
            x_vector = -x_vector;
        } else {
            x+=x_vector;
        }
        if(y+y_vector>=592 || y+y_vector<=8){
            y_vector = -y_vector;
        } else {
            y+=y_vector;
        }
    }

    public void drawCoin(Graphics g) {
        if (!touched){
            int cx = (int)x;
            int cy = (int)y;

            Color rim;
            Color center;
            Color shine;

            if (type == 0) {
                // Bronze
                rim = new Color(134, 69, 31);
                center = new Color(205, 127, 50);
                shine = new Color(255, 203, 145);
            } else if (type == 1) {
                // Silver
                rim = new Color(115, 125, 140);
                center = new Color(192, 192, 192);
                shine = Color.WHITE;
            } else {
                // Gold
                rim = new Color(180, 110, 0);
                center = new Color(255, 215, 0);
                shine = new Color(255, 255, 180);
            }

            g.setColor(rim);
            g.fillOval(cx, cy, 16, 16);

            g.setColor(center);
            g.fillOval(cx + 2, cy + 2, 12, 12);

            g.setColor(shine);
            g.fillOval(cx + 4, cy + 4, 4, 4);
        }
    }
}
