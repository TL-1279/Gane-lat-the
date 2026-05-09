package com.infix.gamelatthe.data.model;

import java.util.Collections;
import java.util.List;

public class GameEngine {

    public BoardGame createBoard(Level level, List<Card> cards) {

        Collections.shuffle(cards);

        return new BoardGame(
                level.getId(),
                cards,
                System.currentTimeMillis()
        );
    }
}