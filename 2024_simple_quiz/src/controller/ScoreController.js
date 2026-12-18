// Scoring logic, moved out of the Quiz view.
// Keeps one answer per question, so changing an answer never double-counts.
class ScoreController {

    constructor(questions, state) {
        this.questions = questions;
        this.state = state; // MyState model that holds the final score
        this.answers = {};  // questionId -> index of chosen answer
    }

    selectAnswer(questionId, answerIndex) {
        this.answers[questionId] = answerIndex;
    }

    isCorrect(questionId) {
        const q = this.questions.find((quest) => quest.id === questionId);
        const chosen = this.answers[questionId];
        return chosen !== undefined && q.answers[chosen].isCorrect;
    }

    getScore() {
        return this.questions.filter((q) => this.isCorrect(q.id)).length;
    }

    getAnsweredCount() {
        return Object.keys(this.answers).length;
    }

    getTotal() {
        return this.questions.length;
    }

    getPercent() {
        return Math.round((100 * this.getScore()) / this.getTotal());
    }

    // Copies the result into the model when the quiz is submitted.
    submit() {
        this.state.setScore(this.getScore());
        this.state.setCount(this.getTotal());
        return { score: this.state.getScore(), total: this.state.getCount() };
    }

    reset() {
        this.answers = {};
        this.state.zeroScore();
    }
}

export default ScoreController;
