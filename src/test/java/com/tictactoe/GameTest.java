package com.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Game 類別的單元測試
 */
@DisplayName("遊戲邏輯核心測試")
class GameTest {
    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game(0); // 使用固定種子確保測試可重現
    }

    @Test
    @DisplayName("應該初始化 3x3 空白棋盤")
    void shouldInitializeEmptyBoard() {
        assertNotNull(game.getBoard());
        assertEquals(3, game.getBoard().getSize());
        assertTrue(game.getBoard().isAllEmpty());
    }

    @Test
    @DisplayName("應該有當前玩家")
    void shouldHaveCurrentPlayer() {
        Player currentPlayer = game.getCurrentPlayer();
        assertNotNull(currentPlayer);
        assertTrue(currentPlayer == Player.X || currentPlayer == Player.O);
    }

    @Test
    @DisplayName("初始遊戲狀態應為進行中")
    void shouldBeInProgressInitially() {
        assertEquals(GameState.IN_PROGRESS, game.getGameState());
        assertFalse(game.isFinished());
    }

    @Test
    @DisplayName("應該能夠佔據空格子")
    void shouldOccupyEmptyCell() {
        Player currentPlayer = game.getCurrentPlayer();
        game.occupyCell(1, 1);
        assertEquals(currentPlayer, game.getBoard().getCell(1, 1));
    }

    @Test
    @DisplayName("佔據格子後應切換玩家")
    void shouldSwitchPlayerAfterOccupy() {
        Player firstPlayer = game.getCurrentPlayer();
        game.occupyCell(1, 1);
        Player secondPlayer = game.getCurrentPlayer();

        assertNotEquals(firstPlayer, secondPlayer);
        assertEquals(firstPlayer.opponent(), secondPlayer);
    }

    @Test
    @DisplayName("不應該佔據已被佔據的格子")
    void shouldNotOccupyOccupiedCell() {
        game.occupyCell(1, 1);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            game.occupyCell(1, 1);
        });

        assertEquals("此格子已被佔據", exception.getMessage());
    }

    @Test
    @DisplayName("應該驗證格子位置有效性")
    void shouldValidateCellPosition() {
        assertThrows(IllegalArgumentException.class, () -> game.occupyCell(0, 1));
        assertThrows(IllegalArgumentException.class, () -> game.occupyCell(1, 4));
        assertThrows(IllegalArgumentException.class, () -> game.occupyCell(-1, 1));
        assertThrows(IllegalArgumentException.class, () -> game.occupyCell(1, 0));
    }

    @Test
    @DisplayName("非當前玩家不應該能佔據格子")
    void shouldNotAllowWrongPlayerToOccupy() {
        Player currentPlayer = game.getCurrentPlayer();
        Player opponent = currentPlayer.opponent();

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            game.occupyCell(1, 1, opponent);
        });

        assertEquals("不是您的回合", exception.getMessage());
    }

    @Test
    @DisplayName("橫排獲勝應正確檢測")
    void shouldDetectRowWin() {
        // 使用 Board 直接設置狀態以測試勝利條件
        game.getBoard().occupyCell(1, 1, Player.X);
        game.getBoard().occupyCell(1, 2, Player.X);
        game.getBoard().occupyCell(1, 3, Player.X);

        // 創建新遊戲並設置相同狀態，觸發檢查
        Game testGame = new Game(0);
        testGame.getBoard().occupyCell(1, 1, Player.X);
        testGame.getBoard().occupyCell(1, 2, Player.X);
        testGame.occupyCell(1, 3, Player.X); // 這會觸發遊戲結束檢查

        assertTrue(testGame.isFinished());
        assertEquals(Player.X, testGame.getWinner());
        assertTrue(testGame.getWinMethod().contains("橫排獲勝"));
    }

    @Test
    @DisplayName("平局應正確檢測")
    void shouldDetectDraw() {
        // 創建平局棋盤
        game.getBoard().occupyCell(1, 1, Player.X);
        game.getBoard().occupyCell(1, 2, Player.O);
        game.getBoard().occupyCell(1, 3, Player.X);
        game.getBoard().occupyCell(2, 1, Player.X);
        game.getBoard().occupyCell(2, 2, Player.O);
        game.getBoard().occupyCell(2, 3, Player.O);
        game.getBoard().occupyCell(3, 1, Player.O);
        game.getBoard().occupyCell(3, 2, Player.X);

        // 創建新遊戲測試
        Game testGame = new Game(0);
        testGame.getBoard().occupyCell(1, 1, Player.X);
        testGame.getBoard().occupyCell(1, 2, Player.O);
        testGame.getBoard().occupyCell(1, 3, Player.X);
        testGame.getBoard().occupyCell(2, 1, Player.X);
        testGame.getBoard().occupyCell(2, 2, Player.O);
        testGame.getBoard().occupyCell(2, 3, Player.O);
        testGame.getBoard().occupyCell(3, 1, Player.O);
        testGame.getBoard().occupyCell(3, 2, Player.X);
        testGame.occupyCell(3, 3, Player.X); // 最後一步觸發檢查

        assertTrue(testGame.isFinished());
        assertTrue(testGame.isDraw());
        assertNull(testGame.getWinner());
    }

    @Test
    @DisplayName("遊戲結束後不應該允許佔據格子")
    void shouldNotAllowOccupyAfterGameEnd() {
        // 創建獲勝狀態
        game.getBoard().occupyCell(1, 1, Player.X);
        game.getBoard().occupyCell(1, 2, Player.X);
        game.occupyCell(1, 3, Player.X);

        assertTrue(game.isFinished());

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            game.occupyCell(2, 1);
        });

        assertEquals("遊戲已結束，無法進行操作", exception.getMessage());
    }
}
