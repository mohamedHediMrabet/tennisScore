package com.kata.tennisScore.tennisScorePoint;


import com.kata.tennisScore.tennisScorePoint.exception.InvalidInputException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputValidationTest {

    @Test
    void should_throw_exception_for_null_input() {
        assertThrows(InvalidInputException.class,
                () -> TennisScorePointApplication.playGame(null));
    }

    @Test
    void should_throw_exception_for_empty_input() {
        assertThrows(InvalidInputException.class,
                () -> TennisScorePointApplication.playGame(""));
    }

    @Test
    void should_throw_exception_for_invalid_character() {
        assertThrows(InvalidInputException.class,
                () -> TennisScorePointApplication.playGame("ABX"));
    }
}