package com.kata.tennisScore.tennisScorePoint.model;

import com.kata.tennisScore.tennisScorePoint.state.GameState;
import com.kata.tennisScore.tennisScorePoint.state.NormalState;
import com.kata.tennisScore.tennisScorePoint.strategy.ScoreFormatter;

import java.util.logging.Logger;

public class TennisGame {

    private static final Logger logger = Logger.getLogger(TennisGame.class.getName());

    private GameState state;
    public int scoreA = 0;
    public int scoreB = 0;

    public TennisGame() {
        this.state = new NormalState();
    }

    public void setState(GameState state) {
        logger.info("Changement d'état: " + state.getClass().getSimpleName());
        this.state = state;
    }

    public void pointWonBy(Player player) {
        state.handlePoint(this, player);
    }

    public String getScore() {
        return ScoreFormatter.format(scoreA, scoreB);
    }
}
