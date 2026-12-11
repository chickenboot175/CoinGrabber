import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;

public class CoinGrabber {
    private Obstacle[] obstacles;
    private Coin[] coins;
    private Player player1, player2;
    public CoinGrabber(int level, int time){
        // instantiate coins
        coins = new Coin[101];

        for (int i = 0; i < coins.length-1; i++) {
        double x = (Math.random() * 790);
        double y = (Math.random() * 590);
        double speed = (Math.random() * 4);
        int type = (Math.random() < 0.35 - 0.10 * level) ? 0 : (Math.random() < (0.40 - 0.04 * level) / (0.65 + 0.10 * level)) ? 1 : 2;
        int direction = (int)(Math.random() * 360);

        coins[i] = new Coin(x, y, speed, type, direction);
        coins[100] = new Coin(x, y, 15, -1, 15);
        }

        obstacles = new Obstacle[5];

        for (int i = 0; i < obstacles.length; i++) {
        int x = (int)(Math.random() * 790);
        int y = (int)(Math.random() * 590);
        int size = (int)(Math.random() * 4);

        obstacles[i] = new Obstacle(x, y, size);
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
                c.move();
                c.drawCoin(g);
            }

            // HUD showcase
            g.setColor(Color.WHITE);
            g.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
            g.drawString("Level: " + level, 20, 30);
            g.drawString("Time: " + (time / 100), 690, 30); 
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
                g.drawString("Game Over!", 247, 250);

                g.setColor(Color.WHITE);
                g.setFont(new Font("Comic Sans MS", Font.PLAIN, 22));
                g.drawString("Player1: "+player1.getScore() +"    Player2: "+ player2.getScore(), 205, 320);

                g.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
                if (player1.getScore()>player2.getScore()){
                    g.drawString("Player1 wins!", 256, 350);
                } else {
                    g.drawString("Player2 wins!", 256, 350);
                }
            }

            
        }
    }

    public void reset(int level){
        coins = new Coin[101];

        for (int i = 0; i < coins.length-1; i++) {
        double x = (Math.random() * 790);
        double y = (Math.random() * 590);
        double speed = (Math.random() * 4);
        int type = (Math.random() < 0.35 - 0.10 * level) ? 0 : (Math.random() < (0.40 - 0.04 * level) / (0.65 + 0.10 * level)) ? 1 : 2;
        int direction = (int)(Math.random() * 360);

        coins[i] = new Coin(x, y, speed, type, direction);
        coins[100] = new Coin(x, y, 15, -1, 15);
        }

        player1.ogPos();
        player2.ogPos();
    }

    public void coin_player_collision(int level){
        if (1<=level&&level<3){
            //player1
            for (Coin c : coins){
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
                c.respawn();
            }
        }
        
    }
    public void movement(int player, int direction){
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

    }
}
