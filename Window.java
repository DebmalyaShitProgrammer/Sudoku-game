import javax.swing.ImageIcon;
import javax.swing.JFrame;
import java.awt.Color;
import java.awt.Toolkit;
import java.awt.Dimension;

public class Window extends JFrame {
    public Window() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.setSize(screenSize.width, screenSize.height);
        this.setTitle("Sudoku");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.getContentPane().setBackground(new Color(0x121211));

        ImageIcon windowIcon = new ImageIcon("resources/logo.png");
        this.setIconImage(windowIcon.getImage());
    }
}