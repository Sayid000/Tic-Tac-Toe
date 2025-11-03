# language: zh-TW
Feature: FR1 - 遊戲初始化
  作為系統
  我需要能夠初始化一場新的井字遊戲
  以便玩家可以開始進行遊戲

  Rule: 新遊戲必須有空白棋盤和隨機先手玩家

    Scenario: 成功初始化遊戲並指定玩家 X 先手
      Given 系統已啟動
      When 使用者請求開始新遊戲
      Then 遊戲應創建一個 3x3 的空白棋盤
      And 當前玩家應被隨機設定為 X 或 O
      And 遊戲狀態應為「進行中」

    Scenario: 棋盤所有格子初始為空
      Given 系統已啟動
      When 使用者請求開始新遊戲
      Then 棋盤的所有格子應為空
      And 棋盤應包含 9 個格子（3 行 × 3 列）
