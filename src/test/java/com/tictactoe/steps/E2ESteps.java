package com.tictactoe.steps;

import com.tictactoe.Game;
import com.tictactoe.Player;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * E2E 端對端測試的 Step Definitions
 * 支援完整遊戲流程測試
 */
public class E2ESteps {
    private Game game;
    private Exception lastException;

    @When("玩家依序佔據以下格子")
    public void 玩家依序佔據以下格子(DataTable dataTable) {
        List<List<String>> rows = dataTable.asLists();
        // 跳過表頭
        for (int i = 1; i < rows.size(); i++) {
            List<String> row = rows.get(i);
            Player player = Player.valueOf(row.get(0));
            int boardRow = Integer.parseInt(row.get(1));
            int boardCol = Integer.parseInt(row.get(2));

            try {
                game.occupyCell(boardRow, boardCol, player);
                lastException = null;
            } catch (Exception e) {
                lastException = e;
                throw e; // 在 E2E 測試中，我們希望錯誤立即失敗
            }
        }
    }

    @When("玩家 O 佔據第 {int} 行第 {int} 列")
    public void 玩家O佔據第行第列(int row, int col) {
        try {
            game.occupyCell(row, col, Player.O);
            lastException = null;
        } catch (Exception e) {
            lastException = e;
        }
    }

    @Then("棋盤的第 {int} 行第 {int} 列應顯示 O")
    public void 棋盤的第行第列應顯示O(int row, int col) {
        assertEquals(Player.O, game.getBoard().getCell(row, col),
            String.format("第 %d 行第 %d 列應顯示 O", row, col));
    }

    @Then("當前玩家應切換為 X")
    public void 當前玩家應切換為X() {
        assertEquals(Player.X, game.getCurrentPlayer(), "當前玩家應切換為 X");
    }

    @Then("棋盤的第 {int} 行第 {int} 列應顯示 X")
    public void 棋盤的第行第列應顯示X(int row, int col) {
        assertEquals(Player.X, game.getBoard().getCell(row, col),
            String.format("第 %d 行第 %d 列應顯示 X", row, col));
    }

    @Then("棋盤的第 {int} 行第 {int} 列應顯示 {word}")
    public void 棋盤的第行第列應顯示(int row, int col, String playerName) {
        Player expectedPlayer = Player.valueOf(playerName);
        assertEquals(expectedPlayer, game.getBoard().getCell(row, col),
            String.format("第 %d 行第 %d 列應顯示 %s", row, col, playerName));
    }

    // ===== 共享步驟 =====

    @Given("使用者請求開始新遊戲")
    public void 使用者請求開始新遊戲() {
        game = new Game(0); // 使用固定種子確保測試可重現
    }

    @Given("當前玩家為 X")
    public void 當前玩家為X() {
        // 如果當前玩家不是 X，需要重新創建遊戲
        while (game.getCurrentPlayer() != Player.X) {
            game = new Game(System.nanoTime());
        }
    }

    @Given("當前玩家為 O")
    public void 當前玩家為O() {
        // 如果當前玩家不是 O，需要重新創建遊戲
        while (game.getCurrentPlayer() != Player.O) {
            game = new Game(System.nanoTime());
        }
    }

    @When("玩家 X 佔據第 {int} 行第 {int} 列")
    public void 玩家X佔據第行第列(int row, int col) {
        try {
            game.occupyCell(row, col, Player.X);
            lastException = null;
        } catch (Exception e) {
            lastException = e;
        }
    }

    @When("玩家 X 嘗試佔據第 {int} 行第 {int} 列")
    public void 玩家X嘗試佔據第行第列(int row, int col) {
        try {
            game.occupyCell(row, col, Player.X);
            lastException = null;
        } catch (Exception e) {
            lastException = e;
        }
    }

    @When("玩家 O 嘗試佔據第 {int} 行第 {int} 列")
    public void 玩家O嘗試佔據第行第列(int row, int col) {
        try {
            game.occupyCell(row, col, Player.O);
            lastException = null;
        } catch (Exception e) {
            lastException = e;
        }
    }

    @When("任一玩家嘗試佔據任何格子")
    public void 任一玩家嘗試佔據任何格子() {
        // 嘗試佔據一個空格子
        try {
            game.occupyCell(3, 3, Player.X);
            lastException = null;
        } catch (Exception e) {
            lastException = e;
        }
    }

    @Then("遊戲應創建一個 3x3 的空白棋盤")
    public void 遊戲應創建一個3x3的空白棋盤() {
        assertNotNull(game.getBoard(), "棋盤不應為 null");
        assertEquals(3, game.getBoard().getSize(), "棋盤大小應為 3x3");
        assertTrue(game.getBoard().isAllEmpty(), "棋盤應為空白");
    }

    @Then("遊戲狀態應為「進行中」")
    public void 遊戲狀態應為進行中() {
        assertFalse(game.isFinished(), "遊戲狀態應為進行中");
    }

    @Then("當前玩家應被隨機設定為 X 或 O")
    public void 當前玩家應被隨機設定為X或O() {
        Player currentPlayer = game.getCurrentPlayer();
        assertNotNull(currentPlayer, "當前玩家不應為 null");
        assertTrue(
            currentPlayer == Player.X || currentPlayer == Player.O,
            "當前玩家應為 X 或 O"
        );
    }

    @Then("棋盤的所有格子應為空")
    public void 棋盤的所有格子應為空() {
        assertTrue(game.getBoard().isAllEmpty(), "所有格子應為空");
    }

    @Then("當前玩家應切換為 O")
    public void 當前玩家應切換為O() {
        assertEquals(Player.O, game.getCurrentPlayer(), "當前玩家應切換為 O");
    }

    @Then("遊戲應繼續進行")
    public void 遊戲應繼續進行() {
        assertFalse(game.isFinished(), "遊戲應該繼續進行");
    }

    @Then("遊戲應結束")
    public void 遊戲應結束() {
        assertTrue(game.isFinished(), "遊戲應該已結束");
    }

    @Then("獲勝者應為玩家 X")
    public void 獲勝者應為玩家X() {
        assertEquals(Player.X, game.getWinner(), "獲勝者應為玩家 X");
    }

    @Then("獲勝者應為玩家 O")
    public void 獲勝者應為玩家O() {
        assertEquals(Player.O, game.getWinner(), "獲勝者應為玩家 O");
    }

    @Then("獲勝方式應為「橫排獲勝（第 {int} 列）」")
    public void 獲勝方式應為橫排獲勝第列(int row) {
        String expected = String.format("橫排獲勝（第 %d 列）", row);
        assertEquals(expected, game.getWinMethod(), "獲勝方式應為橫排獲勝");
    }

    @Then("獲勝方式應為「豎排獲勝（第 {int} 行）」")
    public void 獲勝方式應為豎排獲勝第行(int col) {
        String expected = String.format("豎排獲勝（第 %d 行）", col);
        assertEquals(expected, game.getWinMethod(), "獲勝方式應為豎排獲勝");
    }

    @Then("獲勝方式應為「對角線獲勝（主對角線）」")
    public void 獲勝方式應為對角線獲勝主對角線() {
        assertEquals("對角線獲勝（主對角線）", game.getWinMethod(),
            "獲勝方式應為主對角線獲勝");
    }

    @Then("獲勝方式應為「對角線獲勝（副對角線）」")
    public void 獲勝方式應為對角線獲勝副對角線() {
        assertEquals("對角線獲勝（副對角線）", game.getWinMethod(),
            "獲勝方式應為副對角線獲勝");
    }

    @Then("結果應為平局")
    public void 結果應為平局() {
        assertTrue(game.isDraw(), "結果應為平局");
    }

    @Then("不應有獲勝者")
    public void 不應有獲勝者() {
        assertNull(game.getWinner(), "不應有獲勝者");
    }

    @Then("系統應拒絕此操作")
    public void 系統應拒絕此操作() {
        assertNotNull(lastException, "應該拋出異常");
    }

    @Then("應顯示錯誤訊息「遊戲已結束，無法進行操作」")
    public void 應顯示錯誤訊息遊戲已結束無法進行操作() {
        assertNotNull(lastException, "應該有錯誤訊息");
        assertEquals("遊戲已結束，無法進行操作", lastException.getMessage());
    }

    @Then("應顯示錯誤訊息「不是您的回合」")
    public void 應顯示錯誤訊息不是您的回合() {
        assertNotNull(lastException, "應該有錯誤訊息");
        assertEquals("不是您的回合", lastException.getMessage());
    }

    @Then("應顯示錯誤訊息「此格子已被佔據」")
    public void 應顯示錯誤訊息此格子已被佔據() {
        assertNotNull(lastException, "應該有錯誤訊息");
        assertEquals("此格子已被佔據", lastException.getMessage());
    }

    @Then("當前玩家應仍為 X")
    public void 當前玩家應仍為X() {
        assertEquals(Player.X, game.getCurrentPlayer(), "當前玩家應仍為 X");
    }

    @Then("當前玩家應仍為 O")
    public void 當前玩家應仍為O() {
        assertEquals(Player.O, game.getCurrentPlayer(), "當前玩家應仍為 O");
    }
}
