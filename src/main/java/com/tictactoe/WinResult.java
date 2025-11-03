package com.tictactoe;

/**
 * 獲勝結果
 *
 * 記錄遊戲結果的詳細資訊
 */
public class WinResult {
    private final GameResult result;
    private final Player winner;
    private final String winMethod;

    /**
     * 建立獲勝結果
     *
     * @param result    遊戲結果類型
     * @param winner    獲勝者（如果有）
     * @param winMethod 獲勝方式
     */
    public WinResult(GameResult result, Player winner, String winMethod) {
        this.result = result;
        this.winner = winner;
        this.winMethod = winMethod;
    }

    /**
     * 建立進行中的結果
     *
     * @return 進行中的結果
     */
    public static WinResult inProgress() {
        return new WinResult(GameResult.IN_PROGRESS, null, null);
    }

    /**
     * 建立平局結果
     *
     * @return 平局結果
     */
    public static WinResult draw() {
        return new WinResult(GameResult.DRAW, null, null);
    }

    /**
     * 建立獲勝結果
     *
     * @param winner    獲勝者
     * @param winMethod 獲勝方式
     * @return 獲勝結果
     */
    public static WinResult win(Player winner, String winMethod) {
        return new WinResult(GameResult.WIN, winner, winMethod);
    }

    public GameResult getResult() {
        return result;
    }

    public Player getWinner() {
        return winner;
    }

    public String getWinMethod() {
        return winMethod;
    }

    public boolean isWin() {
        return result == GameResult.WIN;
    }

    public boolean isDraw() {
        return result == GameResult.DRAW;
    }

    public boolean isInProgress() {
        return result == GameResult.IN_PROGRESS;
    }
}
