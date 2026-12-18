package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.demo.model.questions.QuestionTrueFalse;

class ScoreTest {

    private final QuestionTrueFalse trueQ = new QuestionTrueFalse("Sky is blue", true);
    private final QuestionTrueFalse falseQ = new QuestionTrueFalse("Sun is cold", false);

    @Test
    void newScoreIsEmpty() {
        Score s = new Score();
        assertEquals(0, s.getAnswered());
        assertEquals(0, s.getCorrect());
        assertEquals(0, s.getPercent());
        assertTrue(s.getAnswers().isEmpty());
    }

    @Test
    void recordReturnsCorrectness() {
        Score s = new Score();
        assertTrue(s.record(trueQ, true).isCorrect());
        assertTrue(s.record(falseQ, false).isCorrect());
        assertFalse(s.record(trueQ, false).isCorrect());
    }

    @Test
    void tallyAndPercent() {
        Score s = new Score();
        s.record(trueQ, true);
        s.record(falseQ, true);
        s.record(falseQ, false);
        assertEquals(3, s.getAnswered());
        assertEquals(2, s.getCorrect());
        assertEquals(66, s.getPercent());
    }

    @Test
    void answersKeepHistoryInOrder() {
        Score s = new Score();
        s.record(trueQ, false);
        s.record(falseQ, false);
        Score.Answer first = s.getAnswers().get(0);
        assertEquals("Sky is blue", first.question());
        assertFalse(first.given());
        assertTrue(first.expected());
        assertEquals("Sun is cold", s.getAnswers().get(1).question());
    }
}
