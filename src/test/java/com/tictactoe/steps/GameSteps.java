package com.tictactoe.steps;

import com.tictactoe.Game;
import com.tictactoe.GameState;
import com.tictactoe.Player;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * FR1-FR2 遊戲初始化和佔據格子的 Step Definitions
 */
public class GameSteps {
    private Game game;
    private Exception lastException;

    @Given("系統已啟動")
    public void 系統已啟動() {
        // 系統已啟動，無需額外操作
    }

    @When("使用者請求開始新遊戲")
    public void 使用者請求開始新遊戲() {
        game = new Game();
    }

    @Then("遊戲應創建一個 3x3 的空白棋盤")
    public void 遊戲應創建一個3x3的空白棋盤() {
        assertNotNull(game.getBoard(), "棋盤不應為 null");
        assertEquals(3, game.getBoard().getSize(), "棋盤大小應為 3x3");
        assertTrue(game.getBoard().isAllEmpty(), "棋盤應為空白");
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

    @Then("遊戲狀態應為「進行中」")
    public void 遊戲狀態應為進行中() {
        assertEquals(GameState.IN_PROGRESS, game.getGameState(), "遊戲狀態應為進行中");
    }

    @Then("棋盤的所有格子應為空")
    public void 棋盤的所有格子應為空() {
        assertTrue(game.getBoard().isAllEmpty(), "所有格子應為空");
    }

    @Then("棋盤應包含 {int} 個格子（{int} 行 × {int} 列）")
    public void 棋盤應包含個格子行列(int totalCells, int rows, int cols) {
        assertEquals(rows, game.getBoard().getSize(), "棋盤行數應符合");
        assertEquals(cols, game.getBoard().getSize(), "棋盤列數應符合");
        assertEquals(rows * cols, totalCells, "總格子數應符合");
    }

    // ===== FR2: 佔據棋盤格子 =====

    @Given("遊戲已開始")
    public void 遊戲已開始() {
        game = new Game(0); // 使用固定種子以確保測試可重現
    }

    @Given("棋盤為空白狀態")
    public void 棋盤為空白狀態() {
        assertTrue(game.getBoard().isAllEmpty(), "棋盤應為空白");
    }

    @Given("當前玩家為 X")
    public void 當前玩家為X() {
        // 如果當前玩家不是 X，需要重新創建遊戲
        while (game.getCurrentPlayer() != Player.X) {
            game = new Game(System.nanoTime());
        }
    }

    @Given("棋盤的第 {int} 行第 {int} 列為空")
    public void 棋盤的第行第列為空(int row, int col) {
        assertTrue(game.getBoard().isEmpty(row, col),
            String.format("第 %d 行第 %d 列應為空", row, col));
    }

    @Given("棋盤狀態如下")
    public void 棋盤狀態如下(DataTable dataTable) {
        List<List<String>> rows = dataTable.asLists();
        for (int row = 0; row < rows.size(); row++) {
            List<String> cols = rows.get(row);
            for (int col = 0; col < cols.size(); col++) {
                String cell = cols.get(col).trim();
                if (!cell.isEmpty()) {
                    Player player = Player.valueOf(cell);
                    // 直接操作 Board，繞過 Game 的玩家檢查
                    game.getBoard().occupyCell(row + 1, col + 1, player);
                }
            }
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

    @When("玩家 O 嘗試佔據第 {int} 行第 {int} 列")
    public void 玩家O嘗試佔據第行第列(int row, int col) {
        try {
            game.occupyCell(row, col, Player.O);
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

    @Then("棋盤的第 {int} 行第 {int} 列應顯示 X")
    public void 棋盤的第行第列應顯示X(int row, int col) {
        assertEquals(Player.X, game.getBoard().getCell(row, col),
            String.format("第 %d 行第 %d 列應顯示 X", row, col));
    }

    @Then("當前玩家應切換為 O")
    public void 當前玩家應切換為O() {
        assertEquals(Player.O, game.getCurrentPlayer(), "當前玩家應切換為 O");
    }

    @Then("系統應拒絕此操作")
    public void 系統應拒絕此操作() {
        assertNotNull(lastException, "應該拋出異常");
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

    @Then("棋盤的第 {int} 行第 {int} 列應保持為空")
    public void 棋盤的第行第列應保持為空(int row, int col) {
        assertTrue(game.getBoard().isEmpty(row, col),
            String.format("第 %d 行第 %d 列應保持為空", row, col));
    }

    @Then("當前玩家應仍為 X")
    public void 當前玩家應仍為X() {
        assertEquals(Player.X, game.getCurrentPlayer(), "當前玩家應仍為 X");
    }

    @Then("棋盤的第 {int} 行第 {int} 列應仍顯示 O")
    public void 棋盤的第行第列應仍顯示O(int row, int col) {
        assertEquals(Player.O, game.getBoard().getCell(row, col),
            String.format("第 %d 行第 %d 列應仍顯示 O", row, col));
    }

    @Then("操作應成功")
    public void 操作應成功() {
        assertNull(lastException, "操作不應拋出異常");
    }

    @Then("操作應失敗")
    public void 操作應失敗() {
        assertNotNull(lastException, "操作應拋出異常");
    }
}
