import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.BoxLayout;
import javax.swing.Box;
import java.awt.Color;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.Component;

public class Credits extends JPanel {
    public Credits() {
        FontLoader.loadFont("resources\\Ubuntu-Regular.ttf", 50);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(0x121211));

        // Title of the page
        JLabel title = new JLabel("Credits");
        title.setForeground(new Color(0xb50d15));
        title.setFont(new Font("Ubuntu", Font.BOLD, 75));
        title.setMaximumSize(new Dimension(500, 100));
        title.setPreferredSize(new Dimension(500, 100));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        // Debmalya Bose
        JLabel debmalya = new JLabel("Debmalya Bose - Lead Programmer and Designer.");
        debmalya.setForeground(Color.WHITE);
        debmalya.setFont(new Font("Ubuntu", Font.BOLD, 25));
        debmalya.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        // Swarnav Sardar
        JLabel swarnav = new JLabel("Swarnav Sardar - Lead Designer and Programmer.");
        swarnav.setForeground(Color.WHITE);
        swarnav.setFont(new Font("Ubuntu", Font.BOLD, 25));
        swarnav.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        // Saumyadeb 
        JLabel saumyadeb = new JLabel("Saumyadeb Manna - Bug tester and Designer.");
        saumyadeb.setForeground(Color.WHITE);
        saumyadeb.setFont(new Font("Ubuntu", Font.BOLD, 25));
        saumyadeb.setAlignmentX(JLabel.CENTER_ALIGNMENT);
        
        // Ayush Ray
        JLabel ayush = new JLabel("Ayush Ray - Helping Programmer and Designer.");
        ayush.setForeground(Color.WHITE);
        ayush.setFont(new Font("Ubuntu", Font.BOLD, 25));
        ayush.setAlignmentX(JLabel.CENTER_ALIGNMENT);

        // Add components with spacing
        add(Box.createVerticalStrut(10));
        add(title);
        add(Box.createVerticalStrut(30));
        add(debmalya);
        add(Box.createVerticalStrut(15));
        add(swarnav);
        add(Box.createVerticalStrut(15));
        add(saumyadeb);
        add(Box.createVerticalStrut(15));
        add(ayush);
        add(Box.createVerticalStrut(10));
    
    }
}