# language: zh-TW
Feature: FR2 - 佔據棋盤格子
  作為玩家
  我想要在輪到我時佔據一個空格子
  以便推進遊戲並嘗試獲勝

  Background:
    Given 遊戲已開始
    And 棋盤為空白狀態

  Rule: 只有當前玩家可以佔據格子

    Scenario: 當前玩家成功佔據空格子
      Given 當前玩家為 X
      And 棋盤的第 1 行第 1 列為空
      When 玩家 X 佔據第 1 行第 1 列
      Then 棋盤的第 1 行第 1 列應顯示 X
      And 當前玩家應切換為 O

    Scenario: 非當前玩家嘗試佔據格子應失敗
      Given 當前玩家為 X
      And 棋盤的第 1 行第 1 列為空
      When 玩家 O 嘗試佔據第 1 行第 1 列
      Then 系統應拒絕此操作
      And 應顯示錯誤訊息「不是您的回合」
      And 棋盤的第 1 行第 1 列應保持為空
      And 當前玩家應仍為 X

  Rule: 已被佔據的格子不能再次被佔據

    Scenario: 嘗試佔據已被佔據的格子應失敗
      Given 當前玩家為 X
      And 棋盤狀態如下
        |   |   |   |
        |   | O |   |
        |   |   |   |
      When 玩家 X 嘗試佔據第 2 行第 2 列
      Then 系統應拒絕此操作
      And 應顯示錯誤訊息「此格子已被佔據」
      And 棋盤的第 2 行第 2 列應仍顯示 O
      And 當前玩家應仍為 X

  Rule: 格子位置必須有效

    Scenario Outline: 驗證格子位置的有效性
      Given 當前玩家為 X
      When 玩家 X 嘗試佔據第 <行> 行第 <列> 列
      Then 操作應<結果>

      Examples:
        | 行 | 列 | 結果   |
        | 1  | 1  | 成功   |
        | 3  | 3  | 成功   |
        | 0  | 1  | 失敗   |
        | 1  | 4  | 失敗   |
        | 4  | 4  | 失敗   |
        | -1 | 1  | 失敗   |
