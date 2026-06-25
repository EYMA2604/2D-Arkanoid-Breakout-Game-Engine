# 🕹️ 2D Arkanoid (Breakout) Game Engine

A high-performance, object-oriented 2D Arkanoid game engine built completely from scratch in Java without relying on third-party gaming frameworks. This architecture serves as an advanced demonstration of pure Object-Oriented Design (OOD), analytical vector mathematics, and decoupled event-driven systems.

## 🚀 Key Architectural & Technical Highlights

### 📐 1. Custom Physics & Analytical Geometry Engine
Instead of basic bounding-box intersections, the engine evaluates precise collision physics through spatial coordinate geometry:
* **Trajectory Intersection Testing:** The `Line` and `LineFormula` classes map out the exact mathematical trajectory vector of a moving `Ball` to dynamically detect upcoming collision points with any `Rectangle` face[cite: 3, 11, 14, 15, 17].
* **Axis-Specific Reflection Vectors:** The `axisIntersection` method maps intersections back to specific boundaries (X or Y axis) to cleanly invert velocity coordinates ($dx$, $dy$) upon impact[cite: 3, 4, 9, 17].
* **Penetration Extraction ($\epsilon$-Thresholding):** Integrates micro-epsilon tolerances ($\text{EPSILON} = 0.0001$) alongside manual position override algorithms to seamlessly extract overlapping sprites and eliminate asset clipping or deadlocks[cite: 3].

### 🔄 2. Composite Game Loop (60 FPS)
* **Unified Pipeline Architecture:** The `SpriteCollection` handles abstract graphic processing, grouping objects into synchronized passes for logic cycles (`timePassed()`) and screen rendering pipelines (`drawOn()`)[cite: 13, 22].
* **Frame-Rate Regulator:** Driven by a calculated frame clock utilizing an adaptive `Sleeper` utility to enforce a strict, stutter-free 60 FPS refresh rate[cite: 10].

### 🔔 3. Asynchronous Event-Driven Communication
* **The Observer Design Pattern:** Built around structural `HitListener` and `HitNotifier` interfaces to minimize compile-time component coupling[cite: 4, 20, 21].
* **Loose Coupling Execution:** When a ball impacts a block, the event is immediately broadcasted to disconnected utility drivers. This smoothly triggers concurrent actions such as score tracking adjustments (`ScoreTrackingListener`), dynamic ball color morphing, and memory-safe entity de-allocation via `BlockRemover` or `BallRemover` controlled by thread-safe atomic `Counter` nodes[cite: 4, 7, 8, 12, 23].

---

## 📂 Codebase Framework

The system architecture is cleanly modularized into localized packages ensuring strict encapsulation:

```text
src/
│
├── geometry/          # Computational math logic: Point, Line, LineFormula, Rectangle, Velocity
├── gameObjects/       # Structural graphic game actors: Ball, Block, Paddle, ScoreIndicator
├── gameUtils/         # Loop lifecycles & controllers: Game, GameEnvironment, SpriteCollection, Removers/Listeners
└── interfaces/        # Decoupling interface layers: Sprite, Collidable, HitListener, HitNotifier
