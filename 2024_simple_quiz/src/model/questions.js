import base from './basic_questions.json';

// Fisher-Yates shuffle with an injectable RNG (so tests can be deterministic).
export function shuffle(arr, rng = Math.random) {
    const out = [...arr];
    for (let i = out.length - 1; i > 0; i--) {
        const j = Math.floor(rng() * (i + 1));
        [out[i], out[j]] = [out[j], out[i]];
    }
    return out;
}

// "What is the square root of n^2?" with n picked at random from 4..10.
export function sqrtQuestion(id, rng = Math.random) {
    const n = 4 + Math.floor(rng() * 7);
    const answers = shuffle([
        { answer: String(n), isCorrect: true },
        { answer: String(n * n), isCorrect: false },
        { answer: String(2 * n), isCorrect: false },
        { answer: String(n + 1), isCorrect: false },
    ], rng);
    return { id, question: `What is the square root of ${n * n}?`, answers };
}

export function buildQuestions(rng = Math.random) {
    return base.map((q) => (q.type === 'sqrt' ? sqrtQuestion(q.id, rng) : q));
}
