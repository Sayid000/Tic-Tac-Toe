package com.tictactoe.gui;

import com.tictactoe.Game;
import com.tictactoe.Player;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 井字遊戲 GUI 主視窗
 *
 * 使用 Java Swing 實作極簡風格的圖形使用者介面
 */
public class TicTacToeGUI extends JFrame {
    private static final int WINDOW_WIDTH = 400;
    private static final int WINDOW_HEIGHT = 500;
    private static final int BUTTON_FONT_SIZE = 48;
    private static final int STATUS_FONT_SIZE = 16;

    private Game game;
    private JLabel statusLabel;
    private JButton[][] cellButtons;
    private JButton restartButton;

    /**
     * 建立 GUI 主視窗
     */
    public TicTacToeGUI() {
        initializeWindow();
        initializeComponents();
        initializeGame();
    }

    /**
     * 初始化視窗設定
     */
    private void initializeWindow() {
        setTitle("井字遊戲 - BDD 測試練習");
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
        setResizable(false);
    }

    /**
     * 初始化所有 GUI 元件
     */
    private void initializeComponents() {
        // 狀態顯示標籤（頂部）
        statusLabel = new JLabel();
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("Microsoft JhengHei", Font.BOLD, STATUS_FONT_SIZE));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(statusLabel, BorderLayout.NORTH);

        // 棋盤面板（中央）
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(Color.DARK_GRAY);
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        cellButtons = new JButton[3][3];
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton button = createCellButton(row, col);
                cellButtons[row][col] = button;
                boardPanel.add(button);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        // 重新開始按鈕（底部）
        JPanel controlPanel = new JPanel(new FlowLayout());
        restartButton = new JButton("重新開始");
        restartButton.setFont(new Font("Microsoft JhengHei", Font.PLAIN, 14));
        restartButton.addActionListener(e -> restartGame());
        controlPanel.add(restartButton);
        add(controlPanel, BorderLayout.SOUTH);
    }

    /**
     * 建立格子按鈕
     *
     * @param row 行索引（0-2）
     * @param col 列索引（0-2）
     * @return 格子按鈕
     */
    private JButton createCellButton(int row, int col) {
        JButton button = new JButton();
        button.setFont(new Font("Arial", Font.BOLD, BUTTON_FONT_SIZE));
        button.setFocusPainted(false);
        button.setBackground(Color.WHITE);
        button.addActionListener(new CellClickListener(row + 1, col + 1));
        return button;
    }

    /**
     * 初始化遊戲
     */
    private void initializeGame() {
        game = new Game();
        updateStatusLabel("當前玩家：" + game.getCurrentPlayer());
        resetBoard();
    }

    /**
     * 重置棋盤
     */
    private void resetBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                cellButtons[row][col].setText("");
                cellButtons[row][col].setEnabled(true);
            }
        }
    }

    /**
     * 重新開始遊戲
     */
    private void restartGame() {
        initializeGame();
    }

    /**
     * 更新狀態標籤
     *
     * @param message 狀態訊息
     */
    private void updateStatusLabel(String message) {
        statusLabel.setText(message);
    }

    /**
     * 處理格子點擊事件
     *
     * @param row 行號（1-3）
     * @param col 列號（1-3）
     */
    private void handleCellClick(int row, int col) {
        try {
            // 取得當前玩家
            Player currentPlayer = game.getCurrentPlayer();

            // 佔據格子
            game.occupyCell(row, col);

            // 更新按鈕顯示
            cellButtons[row - 1][col - 1].setText(currentPlayer.toString());
            cellButtons[row - 1][col - 1].setEnabled(false);

            // 檢查遊戲是否結束
            checkGameEnd();

        } catch (IllegalStateException e) {
            // 顯示錯誤訊息
            JOptionPane.showMessageDialog(this, e.getMessage(), "錯誤", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            // 顯示錯誤訊息
            JOptionPane.showMessageDialog(this, e.getMessage(), "錯誤", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * 檢查遊戲是否結束
     */
    private void checkGameEnd() {
        if (game.isFinished()) {
            // 禁用所有格子按鈕
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    cellButtons[row][col].setEnabled(false);
                }
            }

            // 更新狀態標籤
            if (game.isDraw()) {
                updateStatusLabel("平局！");
                JOptionPane.showMessageDialog(this, "遊戲結束 - 平局！", "遊戲結束", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Player winner = game.getWinner();
                updateStatusLabel("玩家 " + winner + " 獲勝！");
                JOptionPane.showMessageDialog(this,
                    "玩家 " + winner + " 獲勝！\n" + game.getWinMethod(),
                    "遊戲結束",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            // 更新當前玩家
            updateStatusLabel("當前玩家：" + game.getCurrentPlayer());
        }
    }

    /**
     * 格子點擊監聽器
     */
    private class CellClickListener implements ActionListener {
        private final int row;
        private final int col;

        public CellClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            handleCellClick(row, col);
        }
    }

    /**
     * 主程式進入點
     *
     * @param args 命令列參數
     */
    public static void main(String[] args) {
        // 使用 Event Dispatch Thread 啟動 GUI
        SwingUtilities.invokeLater(() -> {
            TicTacToeGUI gui = new TicTacToeGUI();
            gui.setVisible(true);
        });
    }
}
