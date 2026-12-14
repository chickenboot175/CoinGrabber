import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class CoinGrabber {
    private Obstacle[] obstacles;
    private Coin[] coins;
    private Player player1, player2;
    private int level = 0;
    private int time = 0;

    public CoinGrabber(){
        obstacles = new Obstacle[5];

        makeObstacles();
        makeDaCoins(40);

        // instantiate players
        player1 = new Player(400, 50);
        player2 = new Player(400, 520);
        player1.setColor(new Color(255, 120, 80));
        player2.setColor(new Color(70, 205, 255));
    }
    private void makeObstacles(){
        for (int i = 0; i < obstacles.length; i++) {
            obstacles[i] = new Obstacle(100 + i*140, 180 + (i%2)*160, 35);
        }
    }
    private void makeDaCoins(int number){
        // instantiate coins
        coins = new Coin[number];

        for (int i = 0; i < number-1; i++) {
        double x = (Math.random() * 790);
        double y = (Math.random() * 590);
        double speed = 0.5 + Math.random() * 3.5;
        int type = (Math.random() < 0.35 - 0.10 * level) ? 0 : (Math.random() < (0.40 - 0.04 * level) / (0.65 + 0.10 * level)) ? 1 : 2;
        int direction = (int)(Math.random() * 360);

        coins[i] = new Coin(x, y, speed, type, direction);
        }
        coins[number-1] = new Coin(Math.random()*760, Math.random()*560, 1.5, -1, (int)(Math.random()*360));
        for (Coin coin : coins) coin.placeOutsideObstacles(obstacles);
    }

    public void drawEverything(Graphics g){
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
            g.drawString("Avoid black coins and gray obstacles!", 210, 470);

        } else if (time > 0) {
            // gameplay bg
            g.setColor(new Color(30, 30, 45));
            g.fillRect(0, 0, 800, 600);

            for (Obstacle obstacle : obstacles) obstacle.draw(g);

            //draw coins
            for (Coin c : coins){
                c.drawCoin(g);
            }

            player1.drawPlayer(g);
            player2.drawPlayer(g);

            // HUD showcase
            g.setColor(Color.WHITE);
            g.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
            g.drawString("Level: " + level, 20, 30);
            g.drawString("Time: " + ((time + 99) / 100), 690, 30); 
            g.drawString("Player1 score: " + player1.getScore(), 20, 60);
            g.drawString("Player2 score: " + player2.getScore(), 20, 90); 
                  

        } else {
            if (level<3){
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
            } else {
                 g.setColor(Color.BLACK);
                g.fillRect(0, 0, 800, 600);

                // complete text
                g.setColor(Color.GREEN);
                g.setFont(new Font("Comic Sans MS", Font.BOLD, 36));
                g.drawString("Game Over!", 302, 250);

                g.setColor(Color.WHITE);
                g.setFont(new Font("Comic Sans MS", Font.PLAIN, 22));
                g.drawString("Player1: "+player1.getScore() +"    Player2: "+ player2.getScore(), 260, 320);

                g.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
                if (player1.getScore()>player2.getScore()){
                    g.drawString("Player1 wins!", 300, 400);
                } else if (player2.getScore()>player1.getScore()) {
                    g.drawString("Player2 wins!", 300, 400);
                } else {
                    g.drawString("Tie!", 371, 350);
                }
            }

            
        }
    }

    public void reset(){
        makeDaCoins(40 + (level-1)*10);

        player1.ogPos();
        player2.ogPos();
    }

    public void coin_player_collision(){
        if (time>0 && level>=1 && level<=3){
            //player1
            for (Coin c : coins){
                c.move(obstacles);
                if (c.checkCollision(player1.getX(),player1.getY()) && !c.touchedBool() && c.getTime()<=0){
                    if (c.getType()== 0){
                        player1.addScore(1);
                    } else if (c.getType()== 1){
                        player1.addScore(3);
                    } else if (c.getType() == 2){
                        player1.addScore(10);
                    } else {
                        player1.addScore(-150);
                    }
                    c.getTouched();
                }
                //player2
                if (c.checkCollision(player2.getX(),player2.getY()) && !c.touchedBool() && c.getTime()<=0){
                    if (c.getType()== 0){
                        player2.addScore(1);
                    } else if (c.getType()== 1){
                        player2.addScore(3);
                    } else if (c.getType() == 2){
                        player2.addScore(10);
                    } else {
                        player2.addScore(-150);
                    }
                    c.getTouched();
                }
                if (c.getTime()>0){
                    c.passTime();
                }
                c.respawn(obstacles);
            }
        }
        
    }
    public void movement(int player, int direction){
        if (time <= 0 || level < 1 || level > 3) return;
        Player moving = player == 1 ? player1 : player2;
        int oldX = moving.getX(), oldY = moving.getY();
        if (player == 1){
            if (direction == 1){
                player1.move(0, -5);
            }
            if (direction == 2){
                player1.move(-5, 0);
            }
            if (direction == 3){
                player1.move(0, 5);
            }
            if (direction == 4){
                player1.move(5, 0);
            }
        } else {
            if (direction == 1){
                player2.move(0, -5);
            }
            if (direction == 2){
                player2.move(-5, 0);
            }
            if (direction == 3){
                player2.move(5, 0);
            }
            if (direction == 4){
                player2.move(0, 5);
            }
        }

        for (Obstacle obstacle : obstacles) {
            if (obstacle.collides(moving.getX(), moving.getY())) {
                moving.move(oldX-moving.getX(), oldY-moving.getY());
                break;
            }
        }
    }
    public int getTime(){
        return time;
    }
    public void changeTime(int change){
        time+=change;
    }
    public void setTime(int time){
        this.time = time;
    }

    public int getLevel(){
        return level;
    }
    public void changeLevel(int change){
        level+=change;
    }
    public void setLevel(int newlevel){
        this.level = newlevel;
    }
}
