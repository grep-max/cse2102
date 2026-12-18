import { layoutQuestion, newPlayer, step, SPACING } from './logic';
import ScoreController from '../controller/ScoreController';
import MyState from '../model/MyState';
import { buildQuestions } from '../model/questions';

const DT = 1 / 60;
const NONE = { x: 0, z: 0, jump: false };
const q1 = buildQuestions(() => 0)[0]; // capital of CT, Hartford is answer index 2

// step until done() returns something, or give up after 5 simulated seconds
function runUntil(p, input, plats, done) {
  for (let i = 0; i < 300; i++) {
    const r = step(p, input, plats, DT);
    const out = done(r, p);
    if (out) return out;
  }
  return null;
}

describe('game logic (unit)', () => {
  test('layout has a start platform plus one per answer', () => {
    const plats = layoutQuestion(q1);
    expect(plats).toHaveLength(4);
    expect(plats[0].answerIndex).toBeNull();
    expect(plats.slice(1).map((p) => p.answerIndex)).toEqual([0, 1, 2]);
    expect(plats[2].x - plats[1].x).toBe(SPACING);
  });

  test('standing still keeps you on the start platform', () => {
    const p = newPlayer();
    const plats = layoutQuestion(q1);
    const r = step(p, NONE, plats, DT);
    expect(r.landed).toBe(plats[0]);
    expect(p.y).toBe(0);
  });

  test('jump only works from the ground', () => {
    const p = newPlayer();
    const plats = layoutQuestion(q1);
    step(p, { ...NONE, jump: true }, plats, DT);
    expect(p.y).toBeGreaterThan(0);
    const vy = p.vy;
    step(p, { ...NONE, jump: true }, plats, DT);
    expect(p.vy).toBeLessThan(vy); // no double jump, gravity only
  });

  test('walking off the front edge makes you fall', () => {
    const p = newPlayer();
    const fell = runUntil(p, { x: 0, z: -1, jump: false }, layoutQuestion(q1), (r) => r.fell);
    expect(fell).toBe(true);
  });

  test('diagonal movement is not faster', () => {
    const a = newPlayer();
    const b = newPlayer();
    step(a, { x: 1, z: 0, jump: false }, [], DT);
    step(b, { x: 1, z: -1, jump: false }, [], DT);
    expect(Math.hypot(b.x, b.z - 1)).toBeCloseTo(a.x, 5);
  });
});

describe('game + controller (functional)', () => {
  test('walking to Hartford and jumping onto it scores a point', () => {
    const plats = layoutQuestion(q1);
    const p = newPlayer();
    const ctrl = new ScoreController([q1], new MyState());

    // walk right on the start platform until lined up with answer 2
    runUntil(p, { x: 1, z: 0, jump: false }, plats, (_, pl) => pl.x >= plats[3].x);
    // run forward and jump across the gap
    runUntil(p, { x: 0, z: -1, jump: false }, plats, (_, pl) => pl.z <= -1.8); // run to the edge
    const landed = runUntil(p, { x: 0, z: -1, jump: true }, plats, (r) => r.landed && r.landed.answerIndex !== null && r.landed);

    expect(landed.answerIndex).toBe(2);
    ctrl.selectAnswer(q1.id, landed.answerIndex);
    expect(ctrl.submit()).toEqual({ score: 1, total: 1 });
  });

  test('jumping onto a wrong answer scores nothing', () => {
    const plats = layoutQuestion(q1);
    const p = newPlayer();
    const ctrl = new ScoreController([q1], new MyState());

    runUntil(p, { x: -1, z: 0, jump: false }, plats, (_, pl) => pl.x <= plats[1].x);
    runUntil(p, { x: 0, z: -1, jump: false }, plats, (_, pl) => pl.z <= -1.8); // run to the edge
    const landed = runUntil(p, { x: 0, z: -1, jump: true }, plats, (r) => r.landed && r.landed.answerIndex !== null && r.landed);

    expect(landed.answerIndex).toBe(0);
    ctrl.selectAnswer(q1.id, landed.answerIndex);
    expect(ctrl.submit().score).toBe(0);
  });

  test('falling leaves the question unanswered and it counts as wrong', () => {
    const plats = layoutQuestion(q1);
    const p = newPlayer();
    const ctrl = new ScoreController([q1], new MyState());
    runUntil(p, { x: 0, z: 1, jump: false }, plats, (r) => r.fell); // walk off the back
    expect(ctrl.submit()).toEqual({ score: 0, total: 1 });
  });
});
