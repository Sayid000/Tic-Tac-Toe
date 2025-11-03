package com.tictactoe;

/**
 * 棋盤狀態管理
 *
 * 管理 3x3 井字遊戲棋盤的狀態
 */
public class Board {
    private static final int SIZE = 3;
    private final Player[][] cells;

    /**
     * 建立一個新的空白棋盤
     */
    public Board() {
        this.cells = new Player[SIZE][SIZE];
    }

    /**
     * 佔據指定的格子
     *
     * @param row    行號（1-3）
     * @param col    列號（1-3）
     * @param player 玩家
     * @throws IllegalArgumentException 如果格子位置無效
     * @throws IllegalStateException    如果格子已被佔據
     */
    public void occupyCell(int row, int col, Player player) {
        validatePosition(row, col);

        int arrayRow = row - 1;
        int arrayCol = col - 1;

        if (cells[arrayRow][arrayCol] != null) {
            throw new IllegalStateException("此格子已被佔據");
        }

        cells[arrayRow][arrayCol] = player;
    }

    /**
     * 取得指定格子的狀態
     *
     * @param row 行號（1-3）
     * @param col 列號（1-3）
     * @return 格子的玩家，如果為空則返回 null
     * @throws IllegalArgumentException 如果格子位置無效
     */
    public Player getCell(int row, int col) {
        validatePosition(row, col);
        return cells[row - 1][col - 1];
    }

    /**
     * 檢查格子是否為空
     *
     * @param row 行號（1-3）
     * @param col 列號（1-3）
     * @return 如果格子為空則返回 true
     * @throws IllegalArgumentException 如果格子位置無效
     */
    public boolean isEmpty(int row, int col) {
        return getCell(row, col) == null;
    }

    /**
     * 檢查棋盤是否已滿
     *
     * @return 如果所有格子都被佔據則返回 true
     */
    public boolean isFull() {
        for (int row = 1; row <= SIZE; row++) {
            for (int col = 1; col <= SIZE; col++) {
                if (isEmpty(row, col)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * 驗證格子位置是否有效
     *
     * @param row 行號（1-3）
     * @param col 列號（1-3）
     * @throws IllegalArgumentException 如果位置無效
     */
    private void validatePosition(int row, int col) {
        if (row < 1 || row > SIZE || col < 1 || col > SIZE) {
            throw new IllegalArgumentException("格子位置無效");
        }
    }

    /**
     * 取得棋盤大小
     *
     * @return 棋盤大小（3）
     */
    public int getSize() {
        return SIZE;
    }

    /**
     * 檢查棋盤是否為空白
     *
     * @return 如果所有格子都為空則返回 true
     */
    public boolean isAllEmpty() {
        for (int row = 1; row <= SIZE; row++) {
            for (int col = 1; col <= SIZE; col++) {
                if (!isEmpty(row, col)) {
                    return false;
                }
            }
        }
        return true;
    }
}
