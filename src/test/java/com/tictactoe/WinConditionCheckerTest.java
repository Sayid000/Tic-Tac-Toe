package com.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * WinConditionChecker 類別的單元測試
 */
@DisplayName("勝利條件檢測器測試")
class WinConditionCheckerTest {
    private Board board;
    private WinConditionChecker checker;

    @BeforeEach
    void setUp() {
        board = new Board();
        checker = new WinConditionChecker(board);
    }

    @Test
    @DisplayName("空白棋盤應該是進行中")
    void emptyBoardShouldBeInProgress() {
        WinResult result = checker.checkGameResult();
        assertTrue(result.isInProgress());
        assertNull(result.getWinner());
    }

    @Test
    @DisplayName("應該檢測橫排獲勝（第1列）")
    void shouldDetectRow1Win() {
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(1, 2, Player.X);
        board.occupyCell(1, 3, Player.X);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isWin());
        assertEquals(Player.X, result.getWinner());
        assertEquals("橫排獲勝（第 1 列）", result.getWinMethod());
    }

    @Test
    @DisplayName("應該檢測橫排獲勝（第2列）")
    void shouldDetectRow2Win() {
        board.occupyCell(2, 1, Player.O);
        board.occupyCell(2, 2, Player.O);
        board.occupyCell(2, 3, Player.O);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isWin());
        assertEquals(Player.O, result.getWinner());
        assertEquals("橫排獲勝（第 2 列）", result.getWinMethod());
    }

    @Test
    @DisplayName("應該檢測豎排獲勝（第1行）")
    void shouldDetectColumn1Win() {
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(2, 1, Player.X);
        board.occupyCell(3, 1, Player.X);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isWin());
        assertEquals(Player.X, result.getWinner());
        assertEquals("豎排獲勝（第 1 行）", result.getWinMethod());
    }

    @Test
    @DisplayName("應該檢測豎排獲勝（第3行）")
    void shouldDetectColumn3Win() {
        board.occupyCell(1, 3, Player.O);
        board.occupyCell(2, 3, Player.O);
        board.occupyCell(3, 3, Player.O);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isWin());
        assertEquals(Player.O, result.getWinner());
        assertEquals("豎排獲勝（第 3 行）", result.getWinMethod());
    }

    @Test
    @DisplayName("應該檢測主對角線獲勝")
    void shouldDetectMainDiagonalWin() {
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(2, 2, Player.X);
        board.occupyCell(3, 3, Player.X);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isWin());
        assertEquals(Player.X, result.getWinner());
        assertEquals("對角線獲勝（主對角線）", result.getWinMethod());
    }

    @Test
    @DisplayName("應該檢測副對角線獲勝")
    void shouldDetectAntiDiagonalWin() {
        board.occupyCell(1, 3, Player.O);
        board.occupyCell(2, 2, Player.O);
        board.occupyCell(3, 1, Player.O);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isWin());
        assertEquals(Player.O, result.getWinner());
        assertEquals("對角線獲勝（副對角線）", result.getWinMethod());
    }

    @Test
    @DisplayName("應該檢測平局")
    void shouldDetectDraw() {
        // 創建平局棋盤
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(1, 2, Player.O);
        board.occupyCell(1, 3, Player.X);
        board.occupyCell(2, 1, Player.X);
        board.occupyCell(2, 2, Player.O);
        board.occupyCell(2, 3, Player.O);
        board.occupyCell(3, 1, Player.O);
        board.occupyCell(3, 2, Player.X);
        board.occupyCell(3, 3, Player.X);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isDraw());
        assertNull(result.getWinner());
    }

    @Test
    @DisplayName("未填滿的棋盤不應該是平局")
    void incompleteBoardShouldNotBeDraw() {
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(2, 2, Player.O);

        WinResult result = checker.checkGameResult();
        assertTrue(result.isInProgress());
        assertFalse(result.isDraw());
    }
}
