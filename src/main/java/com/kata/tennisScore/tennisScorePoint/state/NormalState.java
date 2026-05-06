package com.kata.tennisScore.tennisScorePoint.state;


import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;

import java.util.logging.Level;
import java.util.logging.Logger;

public class NormalState implements GameState {

    private static final Logger logger = Logger.getLogger(NormalState.class.getName());

    @Override
    public void handlePoint(TennisGame game, Player player) {
        try {
            if (player == Player.A) {
                game.scoreA++;
            }
            else {
                game.scoreB++;
            }

            if (game.scoreA >= 3
                    && game.scoreB >= 3
                    && game.scoreA == game.scoreB) {
                game.setState(new DeuceState());
                System.out.println("Deuce");
                return;
            }

            if (isWinning(game)) {
                game.setState(new WinState(player));
                logger.log(Level.INFO, "Player " + player + " wins the game");
                return;
            }

            System.out.println(game.getScore());

        } catch (Exception e) {
            logger.log(Level.SEVERE, "Erreur NormalState", e);
        }
    }

    private boolean isWinning(TennisGame game) {
        return (game.scoreA >= 4
                && game.scoreA - game.scoreB >= 2)
                ||
                (game.scoreB >= 4
                 && game.scoreB - game.scoreA >= 2);
    }
}