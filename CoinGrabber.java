import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

public class CoinGrabber {
    private Obstacle[] obstacles;
    private Coin[] coins;
    private Player player1, player2;
    public CoinGrabber(int level, int time){
        // instantiate coins
        coins = new Coin[100];

        for (int i = 0; i < coins.length; i++) {
        double x = (Math.random() * 790);
        double y = (Math.random() * 590);
        double speed = (Math.random() * 4);
        int type = (int)(Math.pow(Math.random(), 1.0 / (level + 1)) * 3);
        int direction = (int)(Math.random() * 360);

        coins[i] = new Coin(x, y, speed, type, direction);
        }

        obstacles = new Obstacle[5];

        for (int i = 0; i < obstacles.length; i++) {
        int x = (int)(Math.random() * 790);
        int y = (int)(Math.random() * 590);
        int speed = (int)(Math.random() * 4);
        int type = (int)(Math.pow(Math.random(), 1.0 / (level + 1)) * 3);

        obstacles[i] = new Obstacle(x, y, size, speed);
        }

        // instantiate players
        player1 = new Player(400, 50);
        player2 = new Player(400, 520);
    }
    public void drawEverything(Graphics g, int level, int time){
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

            //draw coins
            for (Coin c : coins){
                c.drawCoin(g);
            }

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
    public void coin_movement(Graphics g){
        for (Coin c : coins){
            c.move();
            c.drawCoin(g);
        }
    }
    public void coin_player_collision(){
        //player1
        for (Coin c : coins){
            if (c.checkCollision(player1.getX(),player1.getY()) && !c.touchedBool()){
                if (c.getType()==1){
                    player1.addScore(1);
                } else if (c.getType()==2){
                    player1.addScore(3);
                } else {
                    player1.addScore(5);
                }
                c.getTouched();
            }
            //player2
            if (c.checkCollision(player2.getX(),player2.getY()) && !c.touchedBool()){
                if (c.getType()==1){
                    player2.addScore(1);
                } else if (c.getType()==2){
                    player2.addScore(3);
                } else {
                    player2.addScore(10);
                }
                c.getTouched();
            }
        }
        
    }
    public void movement(int player, int direction){
        if (player==1){
            if (direction == 1){
                player1.move(0, -3);
            }
            if (direction == 2){
                player1.move(-3, 0);
            }
            if (direction == 3){
                player1.move(0, 3);
            }
            if (direction == 4){
                player1.move(3, 0);
            }
        } else {
            if (direction == 1){
                player2.move(0, -3);
            }
            if (direction == 2){
                player2.move(-3, 0);
            }
            if (direction == 3){
                player2.move(3, 0);
            }
            if (direction == 4){
                player2.move(0, 3);
            }
        }

    }
}
