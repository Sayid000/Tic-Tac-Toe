# language: zh-TW
Feature: FR5 - 對角線獲勝檢測
  作為系統
  我需要檢測玩家是否在對角線上獲勝
  以便正確判定遊戲結果

  Rule: 同一玩家佔據對角線的三個格子即獲勝

    Scenario: 玩家 X 佔據主對角線獲勝（左上到右下）
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | O | O |
        |   | X |   |
        | O |   | X |
      When 系統檢查遊戲狀態
      Then 遊戲應結束
      And 獲勝者應為玩家 X
      And 獲勝方式應為「對角線獲勝（主對角線）」

    Scenario: 玩家 O 佔據副對角線獲勝（右上到左下）
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | X | O |
        |   | O | X |
        | O |   |   |
      When 系統檢查遊戲狀態
      Then 遊戲應結束
      And 獲勝者應為玩家 O
      And 獲勝方式應為「對角線獲勝（副對角線）」

    Scenario: 對角線未完成時遊戲應繼續
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | O |   |
        |   | X |   |
        | O |   |   |
      When 系統檢查遊戲狀態
      Then 遊戲應繼續進行
      And 不應有獲勝者
