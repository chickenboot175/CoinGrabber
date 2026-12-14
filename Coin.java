import java.awt.Graphics;
import java.awt.Color;

public class Coin {
    private double x,y; //starting pos
    private double speed, direction;
    private int type; //which color value and that stuff
    private double x_vector, y_vector;
    private boolean touched;
    private int time;
    private int size;

    public Coin(double x, double y, double speed, int type, int direction ){
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.type = type;
        this.direction = Math.toRadians(direction);
        size = type == -1 ? 40 : 16;
        this.x = Math.max(0, Math.min(800-size, x));
        this.y = Math.max(0, Math.min(600-size, y));
        touched = false;
        x_vector = speed * Math.cos(this.direction);
        y_vector = speed * Math.sin(this.direction);

    }
    public double getX(){
    return x;
    }
    public double getY(){
        return y;
    }
    public void getTouched(){
        if (type == -1){
            time += 1000;
        } else {
            touched = !touched;
            time += 5000;
        }
    }
    public void respawn(){
        if (time<=0 && touched){
            touched = false;
            x = Math.random() * (800-size);
            y = Math.random() * (600-size);
        }
    }
    public boolean touchedBool(){
        return touched;
    }
    public int getType(){
        return type;
    }
    public int getTime(){
        return time;
    }
    public boolean checkCollision(double playerX, double playerY) {
        return playerX < x + size &&
            playerX + 30 > x &&
            playerY < y + size &&
            playerY + 30 > y;
    }

    public void passTime(){
        time-=10;
    }
    public void move(){
        if (touched) return;
        x += x_vector;
        y += y_vector;
        boolean bounced = false;
        if (x <= 0 || x >= 800-size) {
            x = Math.max(0, Math.min(800-size, x));
            x_vector = -x_vector;
            bounced = true;
        }
        if (y <= 0 || y >= 600-size) {
            y = Math.max(0, Math.min(600-size, y));
            y_vector = -y_vector;
            bounced = true;
        }
        if (bounced && type != -1) {
            double currentSpeed = Math.hypot(x_vector, y_vector);
            if (currentSpeed > 0) {
                double factor = Math.min(8, currentSpeed + 0.25) / currentSpeed;
                x_vector *= factor;
                y_vector *= factor;
            }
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
            } else if (type == 2){
                // Gold
                rim = new Color(180, 110, 0);
                center = new Color(255, 215, 0);
                shine = new Color(255, 255, 180);
            } else {
                // Black
                rim = new Color(30, 30, 30);
                center = new Color(80, 80, 80);
                shine = new Color(150, 150, 150);
            }
            g.setColor(rim);
            g.fillOval(cx, cy, size, size);

            g.setColor(center);
            g.fillOval(cx + size/8, cy + size/8, size/4*3, size/4*3);

            g.setColor(shine);
            g.fillOval(cx + size/4, cy + size/4, size/4, size/4);
        }
    }
}
