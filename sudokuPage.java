import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class sudokuPage extends JPanel {
    private JButton[][] cells = new JButton[9][9];
    private boolean[][] isPrefilled = new boolean[9][9];
    private int selectedNumber = 0;
    private JButton[] numBtns = new JButton[9];

    public sudokuPage() {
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
        backBtnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 0)); // Top and left margin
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

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
            }
        };

        gridPanel.setLayout(new GridLayout(9, 9, 0, 0));
        gridPanel.setBackground(new Color(0x121211));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Initialize board and cells from gameLogic.board
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                JButton cell = new JButton();
                cell.setFont(new Font("Ubuntu", Font.BOLD, 22));
                cell.setPreferredSize(new Dimension(50, 50));
                cell.setBackground(Color.BLACK);
                cell.setForeground(Color.WHITE);
                cell.setFocusable(false);

                Color themeRed = new Color(0xb50d15);
                cell.setBorder(BorderFactory.createLineBorder(themeRed, 1));

                // Set thick red border for 3x3 blocks
                int top = (row % 3 == 0) ? 4 : 1;
                int left = (col % 3 == 0) ? 4 : 1;
                int bottom = (row == 8) ? 4 : 1;
                int right = (col == 8) ? 4 : 1;
                cell.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, themeRed));

                int parentRow = row / 3;
                int parentCol = col / 3;
                int subRow = row % 3;
                int subCol = col % 3;
                int value = gameLogic.board[parentRow][parentCol][subRow][subCol];

                if (value != 0) {
                    cell.setText(String.valueOf(value));
                    cell.setBackground(Color.BLACK);
                    cell.setForeground(Color.WHITE);
                    cell.setEnabled(false);
                    isPrefilled[row][col] = true;
                } else {
                    cell.setText("");
                    cell.setBackground(Color.BLACK);
                    cell.setForeground(Color.WHITE);
                    cell.setEnabled(true);
                    isPrefilled[row][col] = false;
                }

                final int r = row, c = col;
                cell.addActionListener(e -> {
                    if (!isPrefilled[r][c] && cell.isEnabled()) {
                        if (selectedNumber != 0) {
                            cell.setText(String.valueOf(selectedNumber));
                            cell.setBackground(Color.BLACK);
                            cell.setForeground(Color.WHITE);
                            int pr = r / 3, pc = c / 3, sr = r % 3, sc = c % 3;
                            gameLogic.board[pr][pc][sr][sc] = selectedNumber;
                        } else if (!cell.getText().isEmpty()) {
                            // Only clear if no number is selected and cell is not empty
                            cell.setText("");
                            cell.setBackground(Color.BLACK);
                            cell.setForeground(Color.WHITE);
                            int pr = r / 3, pc = c / 3, sr = r % 3, sc = c % 3;
                            gameLogic.board[pr][pc][sr][sc] = 0;
                        }
                    }
                });

                cells[row][col] = cell;
                gridPanel.add(cell);
            }
        }

        // Center the gridPanel in the window
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setBackground(new Color(0x121211));
        centerPanel.add(gridPanel, new GridBagConstraints());

        add(centerPanel, BorderLayout.CENTER);

        // button to check if the board is valid
        JButton checkBtn = new JButton("Check Solution");
        checkBtn.setFont(new Font("Ubuntu", Font.BOLD, 20));
        checkBtn.setBackground(new Color(0xb50d15));
        checkBtn.setForeground(Color.WHITE);
        checkBtn.setFocusable(false);
        checkBtn.addActionListener(e -> {
            boolean valid = gameLogic.isValidSudoku();
            JOptionPane.showMessageDialog(this, valid ? "Valid Sudoku!" : "Invalid Sudoku!");
        });

        // "Show Solution" button
        JButton showSolutionBtn = new JButton("Show Solution");
        showSolutionBtn.setFont(new Font("Ubuntu", Font.BOLD, 20));
        showSolutionBtn.setBackground(new Color(0xb50d15));
        showSolutionBtn.setForeground(Color.WHITE);
        showSolutionBtn.setFocusable(false);
        showSolutionBtn.addActionListener(e -> {
            Window solutionFrame = new Window();
            solutionFrame.setTitle("Sudoku Solution");
            solutionFrame.setSize(700, 750);
            solutionFrame.setLocationRelativeTo(null);
            solutionFrame.getContentPane().setBackground(new Color(0x121211));
            solutionFrame.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

            // Create the solution grid panel with fixed size and layout
            JPanel solutionPanel = new JPanel() {
                @Override
                public Dimension getPreferredSize() {
                    return new Dimension(700, 700);
                }
            };
            solutionPanel.setLayout(new GridLayout(9, 9, 0, 0));
            solutionPanel.setBackground(new Color(0x121211));
            Color themeRed = new Color(0xb50d15);

            int[][][][] solvedBoard = gameLogic.solvedBoard != null ? gameLogic.solvedBoard : gameLogic.board;

            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    int pr = row / 3, pc = col / 3, sr = row % 3, sc = col % 3;
                    int value = solvedBoard[pr][pc][sr][sc];
                    JLabel cell = new JLabel(value != 0 ? String.valueOf(value) : "", SwingConstants.CENTER);
                    cell.setFont(new Font("Ubuntu", Font.BOLD, 22));
                    cell.setOpaque(true);
                    cell.setBackground(Color.BLACK);
                    cell.setForeground(Color.WHITE);

                    int top = (row % 3 == 0) ? 4 : 1;
                    int left = (col % 3 == 0) ? 4 : 1;
                    int bottom = (row == 8) ? 4 : 1;
                    int right = (col == 8) ? 4 : 1;
                    cell.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, themeRed));

                    solutionPanel.add(cell);
                }
            }

            // Use BorderLayout for proper centering and sizing
            solutionFrame.setLayout(new BorderLayout());
            solutionFrame.add(solutionPanel, BorderLayout.CENTER);
            solutionFrame.setVisible(true);
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(0x121211));
        bottomPanel.add(checkBtn);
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