package com.kata.tennisScore.tennisScorePoint.state;

import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;

public interface GameState {

    void handlePoint(TennisGame game, Player player);
}
