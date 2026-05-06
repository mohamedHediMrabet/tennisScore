package com.kata.tennisScore.tennisScorePoint.state;

import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;

public class AdvantageState implements GameState {

    private final Player advantagedPlayer;

    public AdvantageState(Player player) {
        this.advantagedPlayer = player;
    }

    @Override
    public void handlePoint(TennisGame game, Player player) {
        if (player == advantagedPlayer) {
            game.setState(new WinState(player));
            System.out.println("Player " + player + " wins the game");
        } else {
            game.setState(new DeuceState());
            System.out.println("Deuce");
        }
    }
}