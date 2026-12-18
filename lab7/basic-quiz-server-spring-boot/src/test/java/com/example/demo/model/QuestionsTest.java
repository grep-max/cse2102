package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.demo.model.questions.ArrayQuestionsTrueFalse;
import com.example.demo.model.questions.QuestionTrueFalse;

class QuestionsTest {

    @Test
    void questionGettersAndSetters() {
        QuestionTrueFalse q = new QuestionTrueFalse("Q", true);
        assertEquals("Q", q.getQuestion());
        assertTrue(q.getAnswer());
        q.setQuestion("R");
        q.setAnswer(false);
        assertEquals("R", q.getQuestion());
        assertFalse(q.getAnswer());
    }

    @Test
    void arrayQuestionsWrapAround() {
        ArrayQuestionsTrueFalse a = new ArrayQuestionsTrueFalse();
        assertEquals(10, a.size());
        assertSame(a.nextQuestion(0), a.nextQuestion(a.size()));
        assertEquals("The earth is the 3rd planet from its star", a.nextQuestion(0).getQuestion());
        assertTrue(a.nextQuestion(0).getAnswer());
    }

    @Test
    void creatingMoreInstancesDoesNotDuplicateQuestions() {
        new ArrayQuestionsTrueFalse();
        assertEquals(10, new ArrayQuestionsTrueFalse().size());
    }

    @Test
    void everyQuestionHasTextAndAnswer() {
        ArrayQuestionsTrueFalse a = new ArrayQuestionsTrueFalse();
        for (int i = 0; i < a.size(); i++) {
            assertFalse(a.nextQuestion(i).getQuestion().isBlank());
            assertNotNull(a.nextQuestion(i).getAnswer());
        }
    }

    @Test
    void getQuestionDelegates() {
        GetQuestion g = new GetQuestion();
        assertEquals(new ArrayQuestionsTrueFalse().size(), g.totalQuestions());
        assertEquals("Jupiter is the largest planet", g.nextQuestion(3).getQuestion());
    }
}
