
import javax.swing.JFrame;

public class Runner {
  public static void main(String[] args) {

    javax.swing.SwingUtilities.invokeLater(() -> {
    JFrame frame = new JFrame("Coin Collector");

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Create panel and add it to the frame
    Screen panel = new Screen();

    frame.add(panel);
    frame.pack();
    frame.setResizable(false);
    frame.setVisible(true);
    panel.requestFocusInWindow();
    panel.animate();
    });
  }
}
