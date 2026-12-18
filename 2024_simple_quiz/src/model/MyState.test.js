import MyState from './MyState';

describe('MyState (unit)', () => {
  test('starts at zero', () => {
    const s = new MyState();
    expect(s.getScore()).toBe(0);
    expect(s.getCount()).toBe(0);
  });

  test('setScore and setCount store values', () => {
    const s = new MyState();
    s.setScore(2);
    s.setCount(3);
    expect(s.getScore()).toBe(2);
    expect(s.getCount()).toBe(3);
  });

  test('increment adds one', () => {
    const s = new MyState();
    s.increment();
    s.increment();
    expect(s.getScore()).toBe(2);
  });

  test('zeroScore resets score and count', () => {
    const s = new MyState();
    s.setScore(5);
    s.setCount(5);
    s.zeroScore();
    expect(s.getScore()).toBe(0);
    expect(s.getCount()).toBe(0);
  });
});
