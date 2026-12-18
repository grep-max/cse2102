// Pure game rules (no three.js), so they can be unit tested.

export const SPEED = 6;       // units / s
export const GRAVITY = -25;   // units / s^2
export const JUMP = 10;       // initial jump velocity
export const FALL_Y = -12;    // below this the player has fallen
export const RADIUS = 0.3;    // how far past an edge you can still stand
export const SPACING = 4;     // distance between answer platforms
export const SPAWN = { x: 0, y: 0, z: 1 };

// Start platform at z=0, one answer platform per answer across a gap at z=-7.
export function layoutQuestion(question) {
    const n = question.answers.length;
    const platforms = [{ x: 0, z: 0, w: n * SPACING, d: 4, top: 0, answerIndex: null }];
    question.answers.forEach((_, i) => {
        platforms.push({ x: (i - (n - 1) / 2) * SPACING, z: -7, w: 3, d: 3, top: 0, answerIndex: i });
    });
    return platforms;
}

export function newPlayer(at = SPAWN) {
    return { x: at.x, y: at.y, z: at.z, vy: 0, onGround: true };
}

export function isOver(p, plat) {
    return Math.abs(p.x - plat.x) <= plat.w / 2 + RADIUS && Math.abs(p.z - plat.z) <= plat.d / 2 + RADIUS;
}

// Advance the player by dt. input = { x, z, jump } with x/z in -1..1.
// Returns the platform stood on (or null) and whether the player fell.
export function step(p, input, platforms, dt) {
    const len = Math.hypot(input.x, input.z) || 1; // no faster diagonals
    p.x += (input.x / len) * SPEED * dt;
    p.z += (input.z / len) * SPEED * dt;

    if (input.jump && p.onGround) p.vy = JUMP;
    p.vy += GRAVITY * dt;
    const prevY = p.y;
    p.y += p.vy * dt;

    p.onGround = false;
    let landed = null;
    for (const plat of platforms) {
        if (p.vy <= 0 && prevY >= plat.top && p.y <= plat.top && isOver(p, plat)) {
            p.y = plat.top;
            p.vy = 0;
            p.onGround = true;
            landed = plat;
        }
    }
    return { landed, fell: p.y < FALL_Y };
}
