package com.example.demo.model.questions;

import java.util.List;

public class ArrayQuestionsTrueFalse {
    // Instance list (was static and re-filled by every constructor call, duplicating questions).
    private final List<QuestionTrueFalse> arrayListQuestionsTF = List.of(
        new QuestionTrueFalse("The earth is the 3rd planet from its star", true),
        new QuestionTrueFalse("The earth and mars have the same atmosphere", false),
        new QuestionTrueFalse("Saturn is the largest planet", false),
        new QuestionTrueFalse("Jupiter is the largest planet", true),
        new QuestionTrueFalse("No planets are retrograde in our solar system", false),
        new QuestionTrueFalse("Venus is the hottest planet in our solar system", true),
        new QuestionTrueFalse("Mercury has more moons than Mars", false),
        new QuestionTrueFalse("Light from the Sun takes about 8 minutes to reach the Earth", true),
        new QuestionTrueFalse("Pluto is classified as a dwarf planet", true),
        new QuestionTrueFalse("Neptune is closer to the Sun than Uranus", false)
    );

    public QuestionTrueFalse nextQuestion(int i) {
        return arrayListQuestionsTF.get(i % arrayListQuestionsTF.size());
    }

    public int size() {
        return arrayListQuestionsTF.size();
    }
}
