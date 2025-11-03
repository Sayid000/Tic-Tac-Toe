package com.tictactoe;

/**
 * 勝利條件檢測器
 *
 * 檢測井字遊戲的所有獲勝條件：
 * - 橫排獲勝
 * - 豎排獲勝
 * - 對角線獲勝
 * - 平局
 */
public class WinConditionChecker {
    private final Board board;

    /**
     * 建立勝利條件檢測器
     *
     * @param board 棋盤
     */
    public WinConditionChecker(Board board) {
        this.board = board;
    }

    /**
     * 檢查遊戲結果
     *
     * @return 遊戲結果
     */
    public WinResult checkGameResult() {
        // 檢查橫排獲勝
        WinResult rowResult = checkRows();
        if (rowResult.isWin()) {
            return rowResult;
        }

        // 檢查豎排獲勝
        WinResult colResult = checkColumns();
        if (colResult.isWin()) {
            return colResult;
        }

        // 檢查對角線獲勝
        WinResult diagonalResult = checkDiagonals();
        if (diagonalResult.isWin()) {
            return diagonalResult;
        }

        // 檢查平局
        if (board.isFull()) {
            return WinResult.draw();
        }

        // 遊戲繼續進行
        return WinResult.inProgress();
    }

    /**
     * 檢查橫排獲勝
     *
     * @return 獲勝結果
     */
    private WinResult checkRows() {
        for (int row = 1; row <= 3; row++) {
            Player first = board.getCell(row, 1);
            if (first != null &&
                first == board.getCell(row, 2) &&
                first == board.getCell(row, 3)) {
                return WinResult.win(first, String.format("橫排獲勝（第 %d 列）", row));
            }
        }
        return WinResult.inProgress();
    }

    /**
     * 檢查豎排獲勝
     *
     * @return 獲勝結果
     */
    private WinResult checkColumns() {
        for (int col = 1; col <= 3; col++) {
            Player first = board.getCell(1, col);
            if (first != null &&
                first == board.getCell(2, col) &&
                first == board.getCell(3, col)) {
                return WinResult.win(first, String.format("豎排獲勝（第 %d 行）", col));
            }
        }
        return WinResult.inProgress();
    }

    /**
     * 檢查對角線獲勝
     *
     * @return 獲勝結果
     */
    private WinResult checkDiagonals() {
        // 主對角線（左上到右下）
        Player center = board.getCell(2, 2);
        if (center != null) {
            if (center == board.getCell(1, 1) && center == board.getCell(3, 3)) {
                return WinResult.win(center, "對角線獲勝（主對角線）");
            }
            // 副對角線（右上到左下）
            if (center == board.getCell(1, 3) && center == board.getCell(3, 1)) {
                return WinResult.win(center, "對角線獲勝（副對角線）");
            }
        }
        return WinResult.inProgress();
    }
}
