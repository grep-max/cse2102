package com.example.demo.controller;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;

import com.example.demo.model.GetQuestion;
import com.example.demo.model.Score;

@SpringBootTest
@AutoConfigureMockMvc
class QuizFunctionalTest {

    @Autowired
    private MockMvc mvc;

    private final GetQuestion questions = new GetQuestion();

    private void answer(MockHttpSession session, boolean value) throws Exception {
        mvc.perform(post("/get_question").session(session).param("answer", String.valueOf(value)))
           .andExpect(redirectedUrl("/get_question"));
    }

    private Score score(MockHttpSession session) {
        return (Score) session.getAttribute("score");
    }

    @Test
    void homePageLinksToQuiz() throws Exception {
        mvc.perform(get("/")).andExpect(status().isOk())
           .andExpect(content().string(containsString("Start quiz")));
    }

    @Test
    void firstQuestionShown() throws Exception {
        mvc.perform(get("/get_question")).andExpect(status().isOk())
           .andExpect(view().name("question"))
           .andExpect(content().string(containsString("Question 1 of " + questions.totalQuestions())))
           .andExpect(content().string(containsString(questions.nextQuestion(0).getQuestion())));
    }

    @Test
    void correctAnswerScoresAndGivesFeedback() throws Exception {
        MockHttpSession session = new MockHttpSession();
        boolean right = questions.nextQuestion(0).getAnswer();
        mvc.perform(post("/get_question").session(session).param("answer", String.valueOf(right)))
           .andExpect(flash().attributeExists("feedback"));
        assertEquals(1, score(session).getCorrect());

        mvc.perform(get("/get_question").session(session))
           .andExpect(content().string(containsString("Question 2 of")))
           .andExpect(content().string(containsString("Score: 1 / 1")));
    }

    @Test
    void wrongAnswerDoesNotScore() throws Exception {
        MockHttpSession session = new MockHttpSession();
        answer(session, !questions.nextQuestion(0).getAnswer());
        assertEquals(1, score(session).getAnswered());
        assertEquals(0, score(session).getCorrect());
    }

    @Test
    void missingAnswerIsRejected() throws Exception {
        MockHttpSession session = new MockHttpSession();
        mvc.perform(post("/get_question").session(session))
           .andExpect(redirectedUrl("/get_question"))
           .andExpect(flash().attributeExists("error"));
        assertEquals(0, score(session).getAnswered());
    }

    @Test
    void finishingShowsResultsAndRestartResets() throws Exception {
        MockHttpSession session = new MockHttpSession();
        for (int i = 0; i < questions.totalQuestions(); i++) {
            answer(session, questions.nextQuestion(i).getAnswer());
        }
        String total = String.valueOf(questions.totalQuestions());
        mvc.perform(get("/get_question").session(session))
           .andExpect(view().name("finished"))
           .andExpect(content().string(containsString(total + " / " + total)));

        // extra posts after the end are ignored
        answer(session, true);
        assertEquals(questions.totalQuestions(), score(session).getAnswered());

        mvc.perform(get("/restart").session(session)).andExpect(redirectedUrl("/get_question"));
        assertEquals(0, score(session).getAnswered());
    }
}
