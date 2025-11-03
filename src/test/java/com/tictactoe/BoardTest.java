package com.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Board 類別的單元測試
 */
@DisplayName("棋盤狀態管理測試")
class BoardTest {
    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    @DisplayName("新棋盤應該是 3x3")
    void shouldBe3x3() {
        assertEquals(3, board.getSize());
    }

    @Test
    @DisplayName("新棋盤應該是空白的")
    void shouldBeEmpty() {
        assertTrue(board.isAllEmpty());
        assertFalse(board.isFull());
    }

    @Test
    @DisplayName("應該能夠佔據格子")
    void shouldOccupyCell() {
        board.occupyCell(1, 1, Player.X);
        assertEquals(Player.X, board.getCell(1, 1));
        assertFalse(board.isEmpty(1, 1));
    }

    @Test
    @DisplayName("佔據格子後棋盤不應該是空白的")
    void shouldNotBeEmptyAfterOccupy() {
        board.occupyCell(1, 1, Player.X);
        assertFalse(board.isAllEmpty());
    }

    @Test
    @DisplayName("不應該佔據已被佔據的格子")
    void shouldNotOccupyOccupiedCell() {
        board.occupyCell(1, 1, Player.X);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            board.occupyCell(1, 1, Player.O);
        });

        assertEquals("此格子已被佔據", exception.getMessage());
    }

    @Test
    @DisplayName("應該驗證格子位置（太小）")
    void shouldValidatePositionTooSmall() {
        assertThrows(IllegalArgumentException.class, () -> board.occupyCell(0, 1, Player.X));
        assertThrows(IllegalArgumentException.class, () -> board.occupyCell(1, 0, Player.X));
        assertThrows(IllegalArgumentException.class, () -> board.occupyCell(-1, 1, Player.X));
    }

    @Test
    @DisplayName("應該驗證格子位置（太大）")
    void shouldValidatePositionTooLarge() {
        assertThrows(IllegalArgumentException.class, () -> board.occupyCell(4, 1, Player.X));
        assertThrows(IllegalArgumentException.class, () -> board.occupyCell(1, 4, Player.X));
    }

    @Test
    @DisplayName("應該正確檢測棋盤是否已滿")
    void shouldDetectFullBoard() {
        // 填滿棋盤
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(1, 2, Player.O);
        board.occupyCell(1, 3, Player.X);
        board.occupyCell(2, 1, Player.O);
        board.occupyCell(2, 2, Player.X);
        board.occupyCell(2, 3, Player.O);
        board.occupyCell(3, 1, Player.X);
        board.occupyCell(3, 2, Player.O);
        board.occupyCell(3, 3, Player.X);

        assertTrue(board.isFull());
        assertFalse(board.isAllEmpty());
    }

    @Test
    @DisplayName("應該能夠取得所有格子的狀態")
    void shouldGetAllCells() {
        board.occupyCell(1, 1, Player.X);
        board.occupyCell(2, 2, Player.O);
        board.occupyCell(3, 3, Player.X);

        assertEquals(Player.X, board.getCell(1, 1));
        assertEquals(Player.O, board.getCell(2, 2));
        assertEquals(Player.X, board.getCell(3, 3));
        assertNull(board.getCell(1, 2));
        assertNull(board.getCell(2, 1));
    }
}
