import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

public class Screen extends JPanel implements KeyListener {

  private CoinGrabber cg;
  

  // Player 1 keybinds
  private volatile boolean w, a, s, d;

  // Player 2 keybinds
  private volatile boolean up, left, right, down;
  //key9 set lvl
  private int level = 1;
  private javax.swing.Timer timer;

  public Screen() {
    setLayout(null);
    setFocusable(true);
    addKeyListener(this);
    cg = new CoinGrabber();
    w = false;
    a = false;
    s = false;
    d = false;
    up = false;
    down = false;
    left = false;
    right = false;

    
  }

  @Override
  public Dimension getPreferredSize() {
    return new Dimension(800, 600);
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    cg.drawEverything(g);

    
  }

  public void animate() {
    if (timer != null) return; //this happens when the timer exists already
    timer = new javax.swing.Timer(10, event -> {//this is making the player move, coin collision check, and reduces the timer every 10 ms
      if (cg.getLevel() > 0 && cg.getTime() > 0) {

        // player 1 movement
        if (w) {
          cg.movement(1, 1);
        }
        if (a) {
          cg.movement(1, 2);
        }
        if (s) {
          cg.movement(1, 3);
        }
        if (d) {
          cg.movement(1, 4);
        }

        // player 2 movement
        if (up) {
          cg.movement(2, 1);
        }
        if (left) {
          cg.movement(2, 2);
        }
        if (right) {
          cg.movement(2, 3);
        }
        if (down) {
          cg.movement(2, 4);
        }
        cg.coin_player_collision();
        cg.changeTime(-1);
      }
      repaint();
    });
    timer.start();
  }

  @Override
  public void keyPressed(KeyEvent e) {
    // spacebar starts next cg.getLevel()
    if (e.getKeyCode() == 32) {
      if (cg.getTime() <= 0 && cg.getLevel()<3) {
        cg.changeLevel(1);
        cg.setTime(3000);
        cg.reset();
      }
    }
    

    // player 1
    if (e.getKeyCode() == 87) {//w
      w = true;
    }
    if (e.getKeyCode() == 65) {//a
      a = true;
    }
    if (e.getKeyCode() == 83) {//s
      s = true;
    }
    if (e.getKeyCode() == 68) {//d 
      d = true;
    }

    // player 2
    if (e.getKeyCode() == 38) {//up key
      up = true;
    }
    if (e.getKeyCode() == 37) {//left key
      left = true;
    }
    if (e.getKeyCode() == 39) {//right key
      right = true;
    }
    if (e.getKeyCode() == 40) {//down key
      down = true;
    }
    //key9 set level things
    if (e.getKeyCode() == 57){//9
    if (level<=3){
      cg.setTime(3000);
      cg.reset();
    } else {
      cg.setTime(0);
    }
    cg.setLevel(level);
      
    }
    if (e.getKeyCode() == 49){//1
      level = 1;

    }
    if (e.getKeyCode() == 50){//2
      level = 2;
    }
    if (e.getKeyCode() == 51){//3
      level = 3;
    }
    if (e.getKeyCode() == 52){//4
      level = 4;
    }
  }

  @Override
  public void keyReleased(KeyEvent e) {
    // player 1
    if (e.getKeyCode() == 87) {
      w = false;
    }
    if (e.getKeyCode() == 65) {
      a = false;
    }
    if (e.getKeyCode() == 83) {
      s = false;
    }
    if (e.getKeyCode() == 68) {
      d = false;
    }

    // player 2
    if (e.getKeyCode() == 38) {
      up = false;
    }
    if (e.getKeyCode() == 37) {
      left = false;
    }
    if (e.getKeyCode() == 39) {
      right = false;
    }
    if (e.getKeyCode() == 40) {
      down = false;
    }
  }

  @Override
  public void keyTyped(KeyEvent e) {}
}