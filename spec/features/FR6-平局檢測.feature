# language: zh-TW
Feature: FR6 - 平局檢測
  作為系統
  我需要檢測遊戲是否為平局
  以便正確結束遊戲並通知玩家

  Rule: 所有格子被佔據且無玩家獲勝時為平局

    Scenario: 棋盤填滿但無獲勝者（典型平局）
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | O | X |
        | X | O | O |
        | O | X | X |
      When 系統檢查遊戲狀態
      Then 遊戲應結束
      And 結果應為平局
      And 不應有獲勝者

    Scenario: 棋盤填滿但無獲勝者（另一種平局情況）
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | X | O |
        | O | O | X |
        | X | O | X |
      When 系統檢查遊戲狀態
      Then 遊戲應結束
      And 結果應為平局
      And 不應有獲勝者

    Scenario: 棋盤未填滿時不應判定為平局
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | O | X |
        | X | O |   |
        | O | X |   |
      When 系統檢查遊戲狀態
      Then 遊戲應繼續進行
      And 不應判定為平局

    Scenario: 棋盤填滿且有獲勝者時不應判定為平局
      Given 遊戲已開始
      And 棋盤狀態如下
        | X | X | X |
        | O | O | X |
        | O | X | O |
      When 系統檢查遊戲狀態
      Then 遊戲應結束
      And 獲勝者應為玩家 X
      And 不應判定為平局
