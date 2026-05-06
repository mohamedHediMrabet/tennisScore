package com.kata.tennisScore.tennisScorePoint.strategy;

public class ScoreFormatter {

    private static final String[] SCORE_MAP = {"0", "15", "30", "40"};

    public static String format(int scoreA, int scoreB) {
        return "Player A : " + convert(scoreA) + " / Player B : " + convert(scoreB);
    }

    private static String convert(int score) {
        if (score < SCORE_MAP.length) return SCORE_MAP[score];
        return "40";
    }
}
