package com.kata.tennisScore.tennisScorePoint;

import com.kata.tennisScore.tennisScorePoint.model.Player;
import com.kata.tennisScore.tennisScorePoint.model.TennisGame;
import com.kata.tennisScore.tennisScorePoint.state.GameState;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class StateTransitionTest {

    @Test
    void should_delegate_to_state() {
        TennisGame game = new TennisGame();

        GameState mockState = mock(GameState.class);

        game.setState(mockState);

        game.pointWonBy(Player.A);

        verify(mockState, times(1)).handlePoint(game, Player.A);
    }
}

