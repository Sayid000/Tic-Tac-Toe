package com.tictactoe;

import java.util.Random;

/**
 * 遊戲邏輯核心
 *
 * 管理井字遊戲的完整流程，包括：
 * - 遊戲初始化
 * - 玩家輪替
 * - 遊戲狀態追蹤
 */
public class Game {
    private final Board board;
    private Player currentPlayer;
    private GameState gameState;
    private final Random random;
    private final WinConditionChecker winChecker;
    private WinResult winResult;

    /**
     * 建立一場新的井字遊戲
     * 隨機決定先手玩家
     */
    public Game() {
        this.board = new Board();
        this.random = new Random();
        this.currentPlayer = randomPlayer();
        this.gameState = GameState.IN_PROGRESS;
        this.winChecker = new WinConditionChecker(board);
        this.winResult = WinResult.inProgress();
    }

    /**
     * 建立一場新的井字遊戲（用於測試，可指定隨機種子）
     *
     * @param seed 隨機種子
     */
    public Game(long seed) {
        this.board = new Board();
        this.random = new Random(seed);
        this.currentPlayer = randomPlayer();
        this.gameState = GameState.IN_PROGRESS;
        this.winChecker = new WinConditionChecker(board);
        this.winResult = WinResult.inProgress();
    }

    /**
     * 取得當前玩家
     *
     * @return 當前玩家
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * 取得遊戲狀態
     *
     * @return 遊戲狀態
     */
    public GameState getGameState() {
        return gameState;
    }

    /**
     * 取得棋盤
     *
     * @return 棋盤物件
     */
    public Board getBoard() {
        return board;
    }

    /**
     * 檢查遊戲是否已結束
     *
     * @return 如果遊戲已結束則返回 true
     */
    public boolean isFinished() {
        return gameState == GameState.FINISHED;
    }

    /**
     * 隨機選擇先手玩家
     *
     * @return 隨機的玩家（X 或 O）
     */
    private Player randomPlayer() {
        return random.nextBoolean() ? Player.X : Player.O;
    }

    /**
     * 佔據指定的格子
     *
     * @param row    行號（1-3）
     * @param col    列號（1-3）
     * @param player 玩家
     * @throws IllegalArgumentException 如果格子位置無效
     * @throws IllegalStateException    如果遊戲已結束、格子已被佔據或不是該玩家的回合
     */
    public void occupyCell(int row, int col, Player player) {
        // 檢查遊戲是否已結束
        if (isFinished()) {
            throw new IllegalStateException("遊戲已結束，無法進行操作");
        }

        // 檢查是否為當前玩家
        if (player != currentPlayer) {
            throw new IllegalStateException("不是您的回合");
        }

        // 佔據格子（Board 會驗證位置和是否已佔據）
        board.occupyCell(row, col, player);

        // 檢查遊戲結果
        checkAndUpdateGameResult();

        // 如果遊戲未結束，切換玩家
        if (!isFinished()) {
            switchPlayer();
        }
    }

    /**
     * 佔據指定的格子（使用當前玩家）
     *
     * @param row 行號（1-3）
     * @param col 列號（1-3）
     * @throws IllegalArgumentException 如果格子位置無效
     * @throws IllegalStateException    如果遊戲已結束或格子已被佔據
     */
    public void occupyCell(int row, int col) {
        occupyCell(row, col, currentPlayer);
    }

    /**
     * 切換到下一位玩家
     */
    protected void switchPlayer() {
        currentPlayer = currentPlayer.opponent();
    }

    /**
     * 檢查並更新遊戲結果
     */
    private void checkAndUpdateGameResult() {
        winResult = winChecker.checkGameResult();
        if (winResult.isWin() || winResult.isDraw()) {
            gameState = GameState.FINISHED;
        }
    }

    /**
     * 取得遊戲結果
     *
     * @return 遊戲結果
     */
    public WinResult getWinResult() {
        return winResult;
    }

    /**
     * 取得獲勝者
     *
     * @return 獲勝者，如果沒有則返回 null
     */
    public Player getWinner() {
        return winResult.getWinner();
    }

    /**
     * 取得獲勝方式
     *
     * @return 獲勝方式，如果沒有則返回 null
     */
    public String getWinMethod() {
        return winResult.getWinMethod();
    }

    /**
     * 檢查是否平局
     *
     * @return 如果平局則返回 true
     */
    public boolean isDraw() {
        return winResult.isDraw();
    }
}
