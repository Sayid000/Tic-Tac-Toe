package com.tictactoe.steps;

import com.tictactoe.Game;
import com.tictactoe.Player;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * FR3-FR7 獲勝條件、平局和遊戲結束的 Step Definitions
 */
public class WinConditionSteps {
    private Game game;
    private Exception lastException;

    @When("系統檢查遊戲狀態")
    public void 系統檢查遊戲狀態() {
        // 遊戲在每次佔據格子後會自動檢查狀態
        // 這個步驟只是為了語義清晰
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

    @Then("獲勝者應為玩家 {word}")
    public void 獲勝者應為玩家(String playerName) {
        Player expectedWinner = Player.valueOf(playerName);
        assertEquals(expectedWinner, game.getWinner(),
            String.format("獲勝者應為玩家 %s", playerName));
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

    @Then("遊戲應繼續進行")
    public void 遊戲應繼續進行() {
        assertFalse(game.isFinished(), "遊戲應該繼續進行");
    }

    @Then("不應有獲勝者")
    public void 不應有獲勝者() {
        assertNull(game.getWinner(), "不應有獲勝者");
    }

    @Then("結果應為平局")
    public void 結果應為平局() {
        assertTrue(game.isDraw(), "結果應為平局");
    }

    @Then("不應判定為平局")
    public void 不應判定為平局() {
        assertFalse(game.isDraw(), "不應判定為平局");
    }

    // 共享的 Given 步驟

    @Given("遊戲已開始")
    public void 遊戲已開始() {
        game = new Game(0);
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
                    game.getBoard().occupyCell(row + 1, col + 1, player);
                }
            }
        }
    }

    // ===== FR7: 遊戲結束後操作限制 =====

    @Given("遊戲已結束")
    public void 遊戲已結束() {
        // 這個步驟將與其他 Given 步驟組合使用
        // 實際的遊戲結束狀態將由棋盤狀態觸發
        if (game == null) {
            game = new Game(0);
        }
    }

    @Given("玩家 X 已獲勝")
    public void 玩家X已獲勝() {
        // 創建一個 X 獲勝的棋盤狀態
        game = new Game(0);
        game.getBoard().occupyCell(1, 1, Player.X);
        game.getBoard().occupyCell(1, 2, Player.X);
        game.getBoard().occupyCell(1, 3, Player.X);
    }

    @Given("玩家 O 已獲勝")
    public void 玩家O已獲勝() {
        // 創建一個 O 獲勝的棋盤狀態
        game = new Game(0);
        game.getBoard().occupyCell(1, 1, Player.O);
        game.getBoard().occupyCell(1, 2, Player.O);
        game.getBoard().occupyCell(1, 3, Player.O);
    }

    @Given("結果為平局")
    public void 結果為平局() {
        // 這個狀態將由棋盤狀態 DataTable 設定
        // 此步驟僅用於語義清晰
    }

    @Given("棋盤的第 {int} 行第 {int} 列為空")
    public void 棋盤的第行第列為空(int row, int col) {
        // 驗證格子為空（與 FR2 共用）
        assertTrue(game.getBoard().isEmpty(row, col),
            String.format("第 %d 行第 %d 列應為空", row, col));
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

    @When("玩家 O 嘗試佔據第 {int} 行第 {int} 列")
    public void 玩家O嘗試佔據第行第列(int row, int col) {
        try {
            game.occupyCell(row, col, Player.O);
            lastException = null;
        } catch (Exception e) {
            lastException = e;
        }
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

    @Then("棋盤的第 {int} 行第 {int} 列應保持為空")
    public void 棋盤的第行第列應保持為空(int row, int col) {
        assertTrue(game.getBoard().isEmpty(row, col),
            String.format("第 %d 行第 %d 列應保持為空", row, col));
    }
}
