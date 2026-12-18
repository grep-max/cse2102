import { buildQuestions, sqrtQuestion, shuffle } from './questions';

describe('questions (unit)', () => {
  test('there are 9 questions with unique ids', () => {
    const qs = buildQuestions();
    expect(qs).toHaveLength(9);
    expect(new Set(qs.map((q) => q.id)).size).toBe(9);
  });

  test('every question has exactly one correct answer', () => {
    buildQuestions().forEach((q) => {
      expect(q.answers.filter((a) => a.isCorrect)).toHaveLength(1);
    });
  });

  test('sqrt question uses 4 at the low end and 10 at the high end', () => {
    expect(sqrtQuestion(2, () => 0).question).toBe('What is the square root of 16?');
    expect(sqrtQuestion(2, () => 0.9999).question).toBe('What is the square root of 100?');
  });

  test('sqrt correct answer is always the square root, n in 4..10', () => {
    for (let i = 0; i < 200; i++) {
      const q = sqrtQuestion(2);
      const square = Number(q.question.match(/\d+/)[0]);
      const right = Number(q.answers.find((a) => a.isCorrect).answer);
      expect(right * right).toBe(square);
      expect(right).toBeGreaterThanOrEqual(4);
      expect(right).toBeLessThanOrEqual(10);
      expect(new Set(q.answers.map((a) => a.answer)).size).toBe(4); // no duplicate choices
    }
  });

  test('shuffle keeps the same items', () => {
    expect(shuffle([1, 2, 3, 4]).sort()).toEqual([1, 2, 3, 4]);
  });
});
