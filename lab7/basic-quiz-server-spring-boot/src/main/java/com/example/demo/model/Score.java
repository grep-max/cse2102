package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.model.questions.QuestionTrueFalse;

/** Per-user quiz progress: every answer given so far, in order. */
public class Score {

    public record Answer(String question, boolean given, boolean expected) {
        public boolean isCorrect() {
            return given == expected;
        }
    }

    private final List<Answer> answers = new ArrayList<>();

    public Answer record(QuestionTrueFalse question, boolean given) {
        Answer a = new Answer(question.getQuestion(), given, question.getAnswer());
        answers.add(a);
        return a;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public int getAnswered() {
        return answers.size();
    }

    public int getCorrect() {
        return (int) answers.stream().filter(Answer::isCorrect).count();
    }

    public int getPercent() {
        return answers.isEmpty() ? 0 : getCorrect() * 100 / answers.size();
    }
}
