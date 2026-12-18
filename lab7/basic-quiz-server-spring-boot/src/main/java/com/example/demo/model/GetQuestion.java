package com.example.demo.model;

import com.example.demo.model.questions.ArrayQuestionsTrueFalse;
import com.example.demo.model.questions.QuestionTrueFalse;

public class GetQuestion {
    private static final ArrayQuestionsTrueFalse arrayListQuestionsTF = new ArrayQuestionsTrueFalse();

    public QuestionTrueFalse nextQuestion(int count) {
        return arrayListQuestionsTF.nextQuestion(count);
    }

    public int totalQuestions() {
        return arrayListQuestionsTF.size();
    }
}
