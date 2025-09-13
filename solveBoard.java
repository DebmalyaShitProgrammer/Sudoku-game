import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class solveBoard extends JPanel {
    private JButton[][] cells = new JButton[9][9];
    private int selectedNumber = 0;
    private JButton[] numBtns = new JButton[9];

    public solveBoard() {
        setLayout(new BorderLayout());
        setBackground(new Color(0x121211));

        // Back button
        JButton backBtn = new JButton("Back");
        backBtn.setFont(new Font("Ubuntu", Font.BOLD, 16));
        backBtn.setBackground(new Color(0xb50d15));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusable(false);
        backBtn.setPreferredSize(new Dimension(110, 40));
        backBtn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.WHITE, 1),
            BorderFactory.createEmptyBorder(8, 24, 8, 24)
        ));

        backBtn.addActionListener(e -> {
            Container window = SwingUtilities.getWindowAncestor(this);
            if (window != null) {
                window.remove(this);
                window.add(homePage.MainPanel, BorderLayout.CENTER);
                window.revalidate();
                window.repaint();
            }
        });

        // Panel to add margin between back button and screen edge
        JPanel backBtnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        backBtnPanel.setBackground(new Color(0x121211));
        backBtnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 0));
        backBtnPanel.add(backBtn);

        // Top panel for number selection
        JPanel numberPanel = new JPanel();
        numberPanel.setLayout(new FlowLayout());
        numberPanel.setBackground(new Color(0x121211));

        JLabel selectLabel = new JLabel("Select Number:");
        selectLabel.setForeground(Color.WHITE);
        selectLabel.setFont(new Font("Ubuntu", Font.BOLD, 20));
        numberPanel.add(selectLabel);

        // Number buttons 1-9
        for (int i = 1; i <= 9; i++) {
            JButton numBtn = new JButton(String.valueOf(i));
            numBtn.setFont(new Font("Ubuntu", Font.BOLD, 20));
            numBtn.setBackground(new Color(0xb50d15));
            numBtn.setForeground(Color.WHITE);
            numBtn.setFocusable(false);
            numBtn.setPreferredSize(new Dimension(50, 50));
            int num = i;
            numBtn.addActionListener(e -> {
                if (selectedNumber == num) {
                    selectNumber(0);
                } else {
                    selectNumber(num);
                }
            });
            numBtns[i - 1] = numBtn;
            numberPanel.add(numBtn);
        }

        // Keyboard number selection for 1-9 (main and numpad)
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int key = e.getKeyCode();
                int num = 0;
                if (key >= KeyEvent.VK_1 && key <= KeyEvent.VK_9) {
                    num = key - KeyEvent.VK_0;
                } else if (key >= KeyEvent.VK_NUMPAD1 && key <= KeyEvent.VK_NUMPAD9) {
                    num = key - KeyEvent.VK_NUMPAD0;
                }
                if (num >= 1 && num <= 9) {
                    if (selectedNumber == num) {
                        selectNumber(0);
                    } else {
                        selectNumber(num);
                    }
                }
            }
        });

        // Top panel with back button and number panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(0x121211));
        topPanel.add(backBtnPanel, BorderLayout.WEST);
        topPanel.add(numberPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        // Center panel for Sudoku grid
        JPanel gridPanel = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
                int panelSize = (int) (Math.min(screenSize.width, screenSize.height) * 0.7);
                panelSize = Math.max(panelSize, 400);
                return new Dimension(panelSize, panelSize);
            }
        };

        gridPanel.setLayout(new GridLayout(9, 9, 0, 0));
        gridPanel.setBackground(new Color(0x121211));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        Color themeRed = new Color(0xb50d15);

        // Initialize blank board
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                JButton cell = new JButton();
                cell.setFont(new Font("Ubuntu", Font.BOLD, 22));
                cell.setPreferredSize(new Dimension(50, 50));
                cell.setBackground(Color.BLACK);
                cell.setForeground(Color.WHITE);
                cell.setFocusable(false);

                // Set thick red border for 3x3 blocks
                int top = (row % 3 == 0) ? 4 : 1;
                int left = (col % 3 == 0) ? 4 : 1;
                int bottom = (row == 8) ? 4 : 1;
                int right = (col == 8) ? 4 : 1;
                cell.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, themeRed));

                cell.setText("");
                cell.setEnabled(true);

                cell.addActionListener(e -> {
                    if (cell.isEnabled()) {
                        if (selectedNumber != 0) {
                            cell.setText(String.valueOf(selectedNumber));
                        } else if (!cell.getText().isEmpty()) {
                            cell.setText("");
                        }
                    }
                    // Request focus back to panel for keyboard selection
                    solveBoard.this.requestFocusInWindow();
                });

                // Keyboard input for cell (only delete/clear)
                cell.addKeyListener(new KeyAdapter() {
                    @Override
                    public void keyPressed(KeyEvent e) {
                        if (cell.isEnabled()) {
                            int key = e.getKeyCode();
                            if (key == KeyEvent.VK_BACK_SPACE || key == KeyEvent.VK_DELETE || key == KeyEvent.VK_0) {
                                cell.setText("");
                            }
                            // Do NOT set cell text for number keys here
                        }
                    }
                });

                cell.setFocusPainted(false);

                cells[row][col] = cell;
                gridPanel.add(cell);
            }
        }

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setBackground(new Color(0x121211));
        centerPanel.add(gridPanel, new GridBagConstraints());

        add(centerPanel, BorderLayout.CENTER);

        // "Show Solution" button
        JButton showSolutionBtn = new JButton("Show Solution");
        showSolutionBtn.setFont(new Font("Ubuntu", Font.BOLD, 20));
        showSolutionBtn.setBackground(new Color(0xb50d15));
        showSolutionBtn.setForeground(Color.WHITE);
        showSolutionBtn.setFocusable(false);
        showSolutionBtn.addActionListener(e -> {
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    String text = cells[row][col].getText();
                    int val = 0;
                    if (!text.isEmpty()) {
                        try {
                            val = Integer.parseInt(text);
                        } catch (NumberFormatException ex) {
                            val = 0;
                        }
                    }
                    int pr = row / 3, pc = col / 3, sr = row % 3, sc = col % 3;
                    solveLogic.board[pr][pc][sr][sc] = val;
                }
            }
            boolean solved = solveLogic.solveSudoku();
            if (!solved) {
                JOptionPane.showMessageDialog(this, "No solution exists for this board!");
                return;
            }

            // Fill the displayed board with the solution and disable all cells
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    int pr = row / 3, pc = col / 3, sr = row % 3, sc = col % 3;
                    int value = solveLogic.board[pr][pc][sr][sc];
                    cells[row][col].setText(value != 0 ? String.valueOf(value) : "");
                    cells[row][col].setEnabled(false); // Disable editing after solution
                }
            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(0x121211));
        bottomPanel.add(showSolutionBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // Request focus so keyboard selection works immediately
        SwingUtilities.invokeLater(this::requestFocusInWindow);
    }

    // Helper to select number and update button colors
    private void selectNumber(int num) {
        selectedNumber = num;
        for (int i = 0; i < numBtns.length; i++) {
            if (num == 0) {
                numBtns[i].setBackground(new Color(0xb50d15));
            } else if (i == num - 1) {
                numBtns[i].setBackground(new Color(0xff5a6a));
            } else {
                numBtns[i].setBackground(new Color(0xb50d15));
            }
        }
    }
}