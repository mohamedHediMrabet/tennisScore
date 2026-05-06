package com.kata.tennisScore.tennisScorePoint.state;


import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;

public class DeuceState implements GameState {

    @Override
    public void handlePoint(TennisGame game, Player player) {
        game.setState(new AdvantageState(player));
        System.out.println("Advantage " + player);
    }
}
