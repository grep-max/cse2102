import React, { useEffect, useRef, useState } from 'react';
import * as THREE from 'three';
import { layoutQuestion, newPlayer, step } from './logic';

// Render at a tiny resolution and let CSS scale it up with pixelated filtering.
const W = 320;
const H = 180;
const ANSWER_COLORS = [0xe04848, 0x3c8ce0, 0xe8c030, 0xa050e0];
const RIGHT = 0x30c050;
const WRONG = 0x606060;
const ARENA = { x: 0, z: 0, w: 28, d: 28, top: 0, answerIndex: null };

function textTexture(lines, w, h, bg) {
    const c = document.createElement('canvas');
    c.width = w;
    c.height = h;
    const g = c.getContext('2d');
    if (bg) {
        g.fillStyle = bg;
        g.fillRect(0, 0, w, h);
    }
    g.font = 'bold 10px monospace';
    g.textAlign = 'center';
    g.textBaseline = 'middle';
    lines.forEach((t, i) => {
        const y = (h / lines.length) * (i + 0.5);
        g.fillStyle = '#000';
        g.fillText(t, w / 2 + 1, y + 1);
        g.fillStyle = '#fff';
        g.fillText(t, w / 2, y);
    });
    const tex = new THREE.CanvasTexture(c);
    tex.magFilter = THREE.NearestFilter;
    tex.minFilter = THREE.NearestFilter;
    return tex;
}

function wrap(text, max) {
    const lines = [''];
    text.split(' ').forEach((word) => {
        const cur = lines[lines.length - 1];
        if (cur && (cur + ' ' + word).length > max) lines.push(word);
        else lines[lines.length - 1] = cur ? cur + ' ' + word : word;
    });
    return lines;
}

function box(w, h, d, color, opts = {}) {
    return new THREE.Mesh(new THREE.BoxGeometry(w, h, d), new THREE.MeshLambertMaterial({ color, ...opts }));
}

function platformMesh(plat, color, opts) {
    const m = box(plat.w, 1, plat.d, color, opts);
    m.position.set(plat.x, plat.top - 0.5, plat.z);
    return m;
}

function makePlayer() {
    const g = new THREE.Group();
    const body = box(0.8, 0.8, 0.8, 0xffffff);
    body.position.y = 0.4;
    g.add(body);
    for (const x of [-0.18, 0.18]) {
        const eye = box(0.12, 0.2, 0.05, 0x000000);
        eye.position.set(x, 0.5, -0.42);
        g.add(eye);
    }
    const hat = box(0.9, 0.15, 0.9, 0xe04848);
    hat.position.y = 0.85;
    g.add(hat);
    return g;
}

function Game({ controller, onRestart }) {
    const mountRef = useRef(null);
    const labelsRef = useRef(null);
    const [hud, setHud] = useState({ mode: 'play', qi: 0, msg: '' });

    useEffect(() => {
        const questions = controller.questions;
        const mount = mountRef.current;

        const renderer = new THREE.WebGLRenderer({ antialias: false });
        renderer.setPixelRatio(1);
        renderer.setSize(W, H, false);
        mount.appendChild(renderer.domElement);

        const scene = new THREE.Scene();
        scene.background = new THREE.Color(0x5c94fc);
        scene.fog = new THREE.Fog(0x5c94fc, 25, 60);
        const camera = new THREE.PerspectiveCamera(60, W / H, 0.1, 100);
        scene.add(new THREE.HemisphereLight(0xffffff, 0x334466, 1.6));
        const sun = new THREE.DirectionalLight(0xffffff, 1.2);
        sun.position.set(3, 10, 4);
        scene.add(sun);

        const playerMesh = makePlayer();
        scene.add(playerMesh);
        const shadow = new THREE.Mesh(
            new THREE.CircleGeometry(0.45, 8),
            new THREE.MeshBasicMaterial({ color: 0x000000, transparent: true, opacity: 0.4 })
        );
        shadow.rotation.x = -Math.PI / 2;
        scene.add(shadow);

        const level = new THREE.Group();
        scene.add(level);

        let mode = 'play';
        let qi = 0;
        let platforms = [];
        let platMeshes = new Map();
        let player = newPlayer();
        let freezeUntil = 0;
        let pending = null;
        let labels = [];
        const v = new THREE.Vector3();

        const clearLevel = () => {
            level.traverse((o) => {
                if (o.geometry) o.geometry.dispose();
                if (o.material) {
                    if (o.material.map) o.material.map.dispose();
                    o.material.dispose();
                }
            });
            level.clear();
            platMeshes = new Map();
            labels.forEach((l) => l.el.remove());
            labels = [];
        };

        const buildQuestion = (i) => {
            clearLevel();
            qi = i;
            const q = questions[i];
            platforms = layoutQuestion(q);
            platforms.forEach((plat) => {
                const color = plat.answerIndex === null ? 0x9c5a2c : ANSWER_COLORS[plat.answerIndex % 4];
                const m = platformMesh(plat, color);
                platMeshes.set(plat, m);
                level.add(m);
                if (plat.answerIndex !== null) {
                    const el = document.createElement('div');
                    el.className = 'answer-tag';
                    el.textContent = q.answers[plat.answerIndex].answer;
                    labelsRef.current.appendChild(el);
                    labels.push({ el, pos: new THREE.Vector3(plat.x, 1.2, plat.z) });
                }
            });
            player = newPlayer();
            setHud({ mode: 'play', qi: i, msg: '' });
        };

        const buildResults = () => {
            clearLevel();
            mode = 'results';
            const { score, total } = controller.submit();
            platforms = [ARENA];
            level.add(platformMesh(ARENA, 0xaee4ff, { transparent: true, opacity: 0.3, depthWrite: false }));
            // frame around the glass so its edges are visible
            for (const [x, z, w, d] of [[0, -14, 28.4, 0.4], [0, 14, 28.4, 0.4], [-14, 0, 0.4, 28.4], [14, 0, 0.4, 28.4]]) {
                const rail = box(w, 0.4, d, 0xffffff);
                rail.position.set(x, -0.2, z);
                level.add(rail);
            }
            // one board per question, lying flat under the glass
            questions.forEach((q, i) => {
                const ok = controller.isCorrect(q.id);
                const chosen = q.answers[controller.answers[q.id]];
                const right = q.answers.find((a) => a.isCorrect);
                const lines = [
                    `#${i + 1} ${ok ? 'RIGHT' : 'WRONG'}`,
                    ...wrap(q.question, 20).slice(0, 2),
                    `YOU: ${chosen ? chosen.answer : 'FELL'}`,
                    `ANS: ${right.answer}`,
                ];
                const board = new THREE.Mesh(
                    new THREE.PlaneGeometry(8, 5.6),
                    new THREE.MeshBasicMaterial({ map: textTexture(lines, 128, 90, ok ? '#1e8a3c' : '#a02828') })
                );
                board.rotation.x = -Math.PI / 2;
                board.position.set(((i % 3) - 1) * 9, -2, (Math.floor(i / 3) - 1) * 8);
                level.add(board);
            });
            player = newPlayer({ x: 0, y: 0, z: 0 });
            setHud({ mode: 'results', score, total, msg: '' });
        };

        const next = () => (qi + 1 < questions.length ? buildQuestion(qi + 1) : buildResults());

        const pause = (msg, then) => {
            setHud((h) => ({ ...h, msg }));
            freezeUntil = performance.now() + 900;
            pending = then;
        };

        const keys = new Set();
        const onKeyDown = (e) => {
            if (['ArrowUp', 'ArrowDown', 'ArrowLeft', 'ArrowRight', ' '].includes(e.key)) e.preventDefault();
            keys.add(e.key.toLowerCase());
            if (mode === 'results' && (e.key === 'r' || e.key === 'R')) onRestart();
        };
        const onKeyUp = (e) => keys.delete(e.key.toLowerCase());
        window.addEventListener('keydown', onKeyDown);
        window.addEventListener('keyup', onKeyUp);
        const held = (...names) => names.some((n) => keys.has(n));
        const readInput = () => ({
            x: (held('arrowright', 'd') ? 1 : 0) - (held('arrowleft', 'a') ? 1 : 0),
            z: (held('arrowdown', 's') ? 1 : 0) - (held('arrowup', 'w') ? 1 : 0),
            jump: held(' '),
        });

        buildQuestion(0);

        let raf;
        let last = performance.now();
        const frame = (now) => {
            raf = requestAnimationFrame(frame);
            // clamp: rAF's first timestamp can be before `last`, and a lag spike must not tunnel through platforms
            const dt = Math.min(Math.max((now - last) / 1000, 0), 1 / 30);
            last = now;

            if (now >= freezeUntil) {
                if (pending) {
                    const fn = pending;
                    pending = null;
                    fn();
                }
                const { landed, fell } = step(player, readInput(), platforms, dt);
                if (mode === 'play' && landed && landed.answerIndex !== null) {
                    const q = questions[qi];
                    controller.selectAnswer(q.id, landed.answerIndex);
                    const ok = q.answers[landed.answerIndex].isCorrect;
                    platMeshes.get(landed).material.color.setHex(ok ? RIGHT : WRONG);
                    pause(ok ? 'CORRECT!' : 'WRONG!', next);
                } else if (fell) {
                    if (mode === 'play') pause('YOU FELL!', next);
                    else player = newPlayer({ x: 0, y: 0, z: 0 });
                }
            }

            playerMesh.position.set(player.x, player.y, player.z);
            const below = platforms
                .filter((p) => p.top <= player.y + 0.01 && Math.abs(player.x - p.x) <= p.w / 2 && Math.abs(player.z - p.z) <= p.d / 2)
                .sort((a, b) => b.top - a.top)[0];
            shadow.visible = !!below;
            if (below) shadow.position.set(player.x, below.top + 0.01, player.z);

            if (mode === 'play') {
                camera.position.set(player.x * 0.6, Math.max(player.y, -2) + 5, player.z + 7);
                camera.lookAt(player.x * 0.6, Math.max(player.y, -2), player.z - 6);
            } else {
                camera.position.set(player.x, 7, player.z + 5);
                camera.lookAt(player.x, -2, player.z - 1);
            }
            labels.forEach(({ el, pos }) => {
                v.copy(pos).project(camera);
                el.style.left = `${(v.x + 1) * 50}%`;
                el.style.top = `${(1 - v.y) * 50}%`;
            });
            renderer.render(scene, camera);
        };
        raf = requestAnimationFrame(frame);

        return () => {
            cancelAnimationFrame(raf);
            window.removeEventListener('keydown', onKeyDown);
            window.removeEventListener('keyup', onKeyUp);
            clearLevel();
            renderer.dispose();
            mount.removeChild(renderer.domElement);
        };
    }, [controller, onRestart]);

    const total = controller.questions.length;
    return (
        <div className="screen">
            <div className="game" ref={mountRef} />
            <div className="labels" ref={labelsRef} />
            <div className="hud">
                {hud.mode === 'play' ? (
                    <>
                        <div className="hud-top">QUESTION {hud.qi + 1}/{total}</div>
                        <div className="hud-question">{controller.questions[hud.qi].question}</div>
                        <div className="hud-hint">Jump onto the right answer!</div>
                    </>
                ) : (
                    <>
                        <div className="hud-top">GAME OVER</div>
                        <div className="hud-score">SCORE {hud.score}/{hud.total}</div>
                        <div className="hud-hint">Look down to review your answers · R to play again</div>
                    </>
                )}
                {hud.msg && <div className={`hud-msg ${hud.msg === 'CORRECT!' ? 'good' : 'bad'}`}>{hud.msg}</div>}
                <div className="hud-controls">ARROWS / WASD MOVE · SPACE JUMP</div>
            </div>
        </div>
    );
}

export default Game;
