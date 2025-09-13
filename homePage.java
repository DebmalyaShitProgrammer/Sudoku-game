import javax.swing.*;
import java.awt.*;

public class homePage {
    public static JPanel MainPanel = new JPanel();
    public static void main(String[] args) {
        Font Ubuntu = FontLoader.loadFont("resources\\Ubuntu-Regular.ttf", 50);

        // Window
        Window window = new Window();
        window.setUndecorated(false);
        window.setExtendedState(JFrame.MAXIMIZED_BOTH);
        window.setLocationRelativeTo(null);
        window.setLayout(new BorderLayout());
        window.getContentPane().setBackground(new Color(0x121211));

        // Main panel for homepage
        MainPanel.setLayout(new BoxLayout(MainPanel, BoxLayout.Y_AXIS));
        MainPanel.setBackground(new Color(0x121211));

        // Title
        JLabel title = new JLabel("Sudoku");
        title.setForeground(new Color(0xb50d15));
        title.setFont(new Font("Ubuntu", Font.BOLD, 75));
        title.setMaximumSize(new Dimension(500, 100));
        title.setPreferredSize(new Dimension(500, 100));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setHorizontalAlignment(SwingConstants.CENTER);

        // Start Button
        JButton start = new JButton("Start game");
        start.setAlignmentX(JButton.CENTER_ALIGNMENT);
        start.setFocusable(false);
        start.setForeground(Color.WHITE);
        start.setBackground(new Color(0x121211));
        start.setFont(new Font("Ubuntu", Font.BOLD, 25));
        start.setMaximumSize(new Dimension(200, 50));
        start.setPreferredSize(new Dimension(200, 50));

        // Solve Button
        JButton solve = new JButton("Bot solve");
        solve.setAlignmentX(JButton.CENTER_ALIGNMENT);
        solve.setFocusable(false);
        solve.setForeground(Color.WHITE);
        solve.setBackground(new Color(0x121211));
        solve.setFont(new Font("Ubuntu", Font.BOLD, 25));
        solve.setMaximumSize(new Dimension(200, 50));
        solve.setPreferredSize(new Dimension(200, 50));
        solve.addActionListener(e -> {
            solveBoard solvePanel = new solveBoard();
            window.remove(MainPanel);
            window.add(solvePanel, BorderLayout.CENTER);
            window.revalidate();
            window.repaint();
        });

        // Credits Button
        JButton credits = new JButton("Credits");
        credits.setAlignmentX(JButton.CENTER_ALIGNMENT);
        credits.setFocusable(false);
        credits.setForeground(Color.WHITE);
        credits.setBackground(new Color(0x121211));
        credits.setFont(new Font("Ubuntu", Font.BOLD, 25));
        credits.setMaximumSize(new Dimension(200, 50));
        credits.setPreferredSize(new Dimension(200, 50));

        // Quit Button
        JButton quit = new JButton("Quit game");
        quit.setAlignmentX(JButton.CENTER_ALIGNMENT);
        quit.setFocusable(false);
        quit.setForeground(Color.WHITE);
        quit.setBackground(new Color(0x121211));
        quit.setFont(new Font("Ubuntu", Font.BOLD, 25));
        quit.setMaximumSize(new Dimension(200, 50));
        quit.setPreferredSize(new Dimension(200, 50));
        quit.addActionListener(e -> {
            window.dispose();
            System.exit(0);
        });

        // Add components to mainPanel
        MainPanel.add(Box.createVerticalStrut(10));
        MainPanel.add(title);
        MainPanel.add(Box.createVerticalStrut(20));
        MainPanel.add(start);
        MainPanel.add(Box.createVerticalStrut(15));
        MainPanel.add(solve); // <-- Add solve button just under start
        MainPanel.add(Box.createVerticalStrut(15));
        MainPanel.add(credits);
        MainPanel.add(Box.createVerticalStrut(15));
        MainPanel.add(quit);

        window.add(MainPanel, BorderLayout.CENTER);

        // Credits panel
        Credits creditPanel = new Credits();

        // "Back" button to Credits panel
        JButton back = new JButton("Back");
        back.setAlignmentX(JButton.CENTER_ALIGNMENT);
        back.setFocusable(false);
        back.setForeground(Color.WHITE);
        back.setBackground(new Color(0xb50d15));
        back.setFont(new Font("Ubuntu", Font.BOLD, 20));
        back.setMaximumSize(new Dimension(150, 40));
        back.setPreferredSize(new Dimension(150, 40));
        creditPanel.add(Box.createVerticalStrut(20));
        creditPanel.add(back);

        // Credits button action: swap panels
        credits.addActionListener(e -> {
            window.remove(MainPanel);
            window.add(creditPanel, BorderLayout.CENTER);
            window.revalidate();
            window.repaint();
        });

        // Back button action: swap back to homepage
        back.addActionListener(e -> {
            window.remove(creditPanel);
            window.add(MainPanel, BorderLayout.CENTER);
            window.revalidate();
            window.repaint();
        });

        // Start Button action: swap to sudokuPage
        start.addActionListener(e -> {
            gameLogic.generateSudokuBoard();
            gameLogic.maskBoard(40); // Leave 40 cells blank for the player
            sudokuPage gamePanel = new sudokuPage();
            window.remove(MainPanel);
            window.add(gamePanel, BorderLayout.CENTER);
            window.revalidate();
            window.repaint();
        });

        window.setVisible(true);
    }
}