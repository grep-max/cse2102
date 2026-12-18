import ScoreController from './ScoreController';
import MyState from '../model/MyState';
import { buildQuestions } from '../model/questions';

const questions = buildQuestions(() => 0); // fixed RNG so the sqrt question is stable

// index of the correct / a wrong answer for a question
const correctIdx = (q) => q.answers.findIndex((a) => a.isCorrect);
const wrongIdx = (q) => q.answers.findIndex((a) => !a.isCorrect);

let state, ctrl;
beforeEach(() => {
  state = new MyState();
  ctrl = new ScoreController(questions, state);
});

describe('ScoreController (unit)', () => {
  test('starts with no answers and zero score', () => {
    expect(ctrl.getScore()).toBe(0);
    expect(ctrl.getAnsweredCount()).toBe(0);
    expect(ctrl.getTotal()).toBe(questions.length);
  });

  test('correct answer scores one', () => {
    ctrl.selectAnswer(questions[0].id, correctIdx(questions[0]));
    expect(ctrl.isCorrect(questions[0].id)).toBe(true);
    expect(ctrl.getScore()).toBe(1);
  });

  test('wrong answer scores zero', () => {
    ctrl.selectAnswer(questions[0].id, wrongIdx(questions[0]));
    expect(ctrl.isCorrect(questions[0].id)).toBe(false);
    expect(ctrl.getScore()).toBe(0);
  });

  test('unanswered question is not correct', () => {
    expect(ctrl.isCorrect(questions[1].id)).toBe(false);
  });

  test('clicking the same correct answer twice does not double count', () => {
    const q = questions[0];
    ctrl.selectAnswer(q.id, correctIdx(q));
    ctrl.selectAnswer(q.id, correctIdx(q));
    expect(ctrl.getScore()).toBe(1);
    expect(ctrl.getAnsweredCount()).toBe(1);
  });

  test('changing a correct answer to a wrong one removes the point', () => {
    const q = questions[0];
    ctrl.selectAnswer(q.id, correctIdx(q));
    ctrl.selectAnswer(q.id, wrongIdx(q));
    expect(ctrl.getScore()).toBe(0);
  });
});

describe('ScoreController + MyState (functional)', () => {
  test('perfect quiz is saved to the model', () => {
    questions.forEach((q) => ctrl.selectAnswer(q.id, correctIdx(q)));
    expect(ctrl.submit()).toEqual({ score: questions.length, total: questions.length });
    expect(state.getScore()).toBe(questions.length);
    expect(ctrl.getPercent()).toBe(100);
  });

  test('mixed quiz gives a partial score', () => {
    ctrl.selectAnswer(questions[0].id, correctIdx(questions[0]));
    ctrl.selectAnswer(questions[1].id, wrongIdx(questions[1]));
    ctrl.selectAnswer(questions[2].id, correctIdx(questions[2]));
    ctrl.submit();
    expect(state.getScore()).toBe(2);
    expect(state.getCount()).toBe(9); // unanswered (fallen) questions still count
    expect(ctrl.getPercent()).toBe(22);
  });

  test('reset clears answers and the model', () => {
    questions.forEach((q) => ctrl.selectAnswer(q.id, correctIdx(q)));
    ctrl.submit();
    ctrl.reset();
    expect(ctrl.getAnsweredCount()).toBe(0);
    expect(state.getScore()).toBe(0);
    expect(state.getCount()).toBe(0);
  });
});
