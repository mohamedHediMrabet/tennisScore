package com.kata.tennisScore.tennisScorePoint;

import com.kata.tennisScore.tennisScorePoint.exception.InvalidInputException;
import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.logging.Level;
import java.util.logging.Logger;

@SpringBootApplication
public class TennisScorePointApplication {


    private static final Logger logger = Logger.getLogger(TennisScorePointApplication.class.getName());

    public static void main(String[] args) {
        try {
            playGame("ABABAA");
        } catch (InvalidInputException e) {
            logger.log(Level.SEVERE, "Erreur", e);
        }
    }

    public static void playGame(String input) throws InvalidInputException {
        if (input == null || input.isEmpty()) {
            throw new InvalidInputException("Entrée vide");
        }

        TennisGame game = new TennisGame();

        for (char c : input.toCharArray()) {
            Player player;

            switch (c) {
                case 'A': player = Player.A; break;
                case 'B': player = Player.B; break;
                default:
                    throw new InvalidInputException("Caractère invalide: " + c);
            }

            game.pointWonBy(player);
        }
    }

}
