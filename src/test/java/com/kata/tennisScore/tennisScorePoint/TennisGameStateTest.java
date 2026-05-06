package com.kata.tennisScore.tennisScorePoint;


import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TennisGameStateTest {

    static Stream<TestCase> provideSimpleSequences() {
        return Stream.of(
                new TestCase("A", "Player A : 15 / Player B : 0"),
                new TestCase("AB", "Player A : 15 / Player B : 15"),
                new TestCase("ABA", "Player A : 30 / Player B : 15"),
                new TestCase("ABAB", "Player A : 30 / Player B : 30"),
                new TestCase("ABABA", "Player A : 40 / Player B : 30")
        );
    }

    @ParameterizedTest
    @MethodSource("provideSimpleSequences")
    void should_compute_score_correctly(TestCase testCase) {
        TennisGame game = new TennisGame();

        for (char c : testCase.input.toCharArray()) {
            game.pointWonBy(Player.valueOf(String.valueOf(c)));
        }

        assertEquals(testCase.expectedScore, game.getScore());
    }

    static class TestCase {
        String input;
        String expectedScore;

        TestCase(String input, String expectedScore) {
            this.input = input;
            this.expectedScore = expectedScore;
        }
    }
}