package com.tictactoe;

/**
 * 玩家定義
 *
 * 井字遊戲的兩位玩家：X 和 O
 */
public enum Player {
    /**
     * 玩家 X
     */
    X,

    /**
     * 玩家 O
     */
    O;

    /**
     * 切換到另一位玩家
     *
     * @return 另一位玩家
     */
    public Player opponent() {
        return this == X ? O : X;
    }

    @Override
    public String toString() {
        return name();
    }
}
