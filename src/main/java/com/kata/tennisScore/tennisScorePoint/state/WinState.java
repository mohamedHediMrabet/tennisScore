package com.kata.tennisScore.tennisScorePoint.state;

import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;

public class WinState implements GameState {

    private final Player winner;

    public WinState(Player winner) {
        this.winner = winner;
    }

    @Override
    public void handlePoint(TennisGame game, Player player) {
        throw new IllegalStateException("Jeu terminé. Gagnant: " + winner);
    }
}