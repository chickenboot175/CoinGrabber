
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class Screen extends JPanel implements KeyListener {

    private Coin[] coins;
    private Player player1, player 2;
    private int level = 0;

    public Screen() {
        setLayout(null);
        setFocusable(true);
        addKeyListener(this);

        // instantiate raindrops
        coins = new Coins[100];

        for (int i = 0; i < coins.length; i++) {
            int x = (int)(Math.random() * 790);
            int y = (int)(Math.random() * 590);
            int speed = (int)(Math.random()*4);
            int type = (int)(Math.pow(Math.random(), 1.0 / (level + 1)) * 3);

            coins[i] = new Coin(x, y,speed,type);
        }

        // instantiate players
        player1 = new Player(, ); //top of screen
        player2 = new Player(, ); //bottom of screen
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 600);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

   
        // switch this to only being when the screen is on whichever level
        if (raining) {
            for (Raindrop raindrop : rain) {
                raindrop.drawRaindrop(g);
            }
        }
    }


    // animate rain
    public void animate() { //switch ts to the coins random movemenet
        while (true) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
                return;
            }

            if (raining) {
                for (Coin coin : rain) {
                    raindrop.moveRaindrop();
                }
            }

            repaint();
        }
    }

    // spacebar toggles rain
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == 32) { //spacebar(start)
            if (time <= 0){
                level +=1 ;
                repaint();
            }
            
        }
        //player 1 
        if (e.getKeyCode() == 87){// W
            
        }
        if (e.getKeyCode() == 65){// A
            
        }
        if (e.getKeyCode() == 83){// S
            
        }
        if (e.getKeyCode() == 68){// D
            
        }

        //player 2 
        if (e.getKeyCode() == 38){// Up
            
        }
        if (e.getKeyCode() == 37){// Left
            
        }
        if (e.getKeyCode() == 39){// Right
            
        }
        if (e.getKeyCode() == 40){// Down
            
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}
}
