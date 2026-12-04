# Cyber City — 2D Java Swing Exploration & Agent Simulation

An interactive 2D top-down cyberpunk simulation built in Java Swing (java.awt & javax.swing) where the player controls an undercover Cyber Agent navigating districts, interacting with AI NPCs, and hacking/unlocking city infrastructure.

## What We Have Done So Far

### Completed Core Modules (4 / 5 Files)
- [x] **Main.java** — Swing JFrame window launcher, high-DPI rendering hints, clean shutdown hooks, and game loop bootstrap.
- [x] **Player.java** — Directional movement, sprint boost mechanics, energy consumption/recharge, health (HP), score tracking, and agent rendering.
- [x] **NPC.java** — Autonomous patrol AI, waypoint/boundary turning, player proximity detection, multi-line cyberpunk dialogue cycling, and visual indicators.
- [x] **BuildingInfo.java** — Interactive city landmarks (Cyber Lab, Plasma Grid, Neon MedBay, Data Vault, Nexus Citadel) with unlock thresholds, energy/heal rewards, collision helpers, and rooftop beacon visuals.
- [ ] **GamePanel.java** — Main 60 FPS game loop, keyboard input handler, HUD overlay, and full world integration *(Up Next)*.

### Key Systems Implemented
1. **Resource Management Loop:** Accessing research/finance buildings costs agent energy (10 pts), while **Plasma Grid** recharges +40 energy and **Neon MedBay** restores +25 HP.
2. **Score-Gated Progression:** High-tier facilities like **Nexus Citadel** remain locked until the player accumulates 450 points across district missions.
3. **Collision & Proximity Detection:** Bounding-box obstacle checks (collidesWithAny) and padded interaction zones (getInteractionZone) trigger contextual [E] Interact prompts.
4. **Custom Procedural Graphics:** Rendered with Graphics2D primitives including neon roof trims, window grids, doorway frames, and status-colored rooftop antenna beacons.

### Planned Controls
- **W / A / S / D** or **Arrow Keys**: Move Cyber Agent across the city
- **Shift**: Activate sprint boost (consumes stamina/energy)
- **E**: Interact with nearby buildings or talk to NPCs
- **R**: Reset city buildings and mission state

### Build & Run (JDK 17+)
```bash
javac *.java
java Main
```

### Milestone Summary
- **Architecture:** Object-oriented separation across entity models (Player, NPC), world structures (BuildingInfo), and window bootstrap (Main).
- **Status:** Core data models and rendering layers verified and merged via feature-branch Pull Requests.

### Next Session Roadmap
- Implement GamePanel.java with Timer-driven game loop, double-buffered rendering, live HUD status bars, and win-condition verification.

## What We Have Done So Far
- Designed and implemented the core 2D Cyber City Java Swing simulation architecture across 5 modular Java classes.
- **Main.java:** Configured the primary `JFrame` application window (`1200x700`), custom title bar, centered screen placement, and thread-safe `SwingUtilities.invokeLater` launch pipeline.
- **Player.java:** Built the controllable `Agent Nova` entity supporting 8-directional WASD/Arrow movement, Shift-activated sprint boost, and viewport boundary clamping.
- **Player Telemetry:** Implemented player energy management, score progression tracking, rectangular hitboxes, and custom neon-visor vector rendering.
- **BuildingInfo.java:** Created 5 distinct Cyber City districts (Cyber Bank, Neon Arcade, Med-Bay Clinic, Data Vault, and Nexus Citadel) with unique coordinates, colors, and reward profiles.
- **Building Mechanics:** Added solid AABB collision detection, proximity interaction radius checks, score-gated unlocking for Nexus Citadel, and sector completion tracking.
- **NPC.java:** Developed autonomous city inhabitants with waypoint patrol routines, building-aware obstacle avoidance, and directional movement vectors.
- **NPC Interactions:** Implemented proximity detection and interactive cyber-intel dialogue exchanges that reward players with hints and bonus score points.
- **GamePanel.java:** Built the double-buffered 60 FPS Swing `Timer` game loop orchestrating real-time physics updates, entity rendering, and state transitions.
- **Input System:** Integrated responsive `KeyAdapter` listeners supporting simultaneous multi-key movement (`WASD`/Arrows), `[SHIFT]` sprint, `[E]` interact, `[P]` pause, and `[R]` world reset.
- **Collision Physics:** Implemented axis-separated horizontal and vertical movement rollback so the player slides smoothly along building walls without getting stuck.
- **World Rendering:** Added anti-aliased `Graphics2D` rendering for the dark cyber grid, central asphalt avenues, and glowing cyan lane dividers.
- **HUD & Alerts:** Designed a translucent top telemetry bar displaying Agent name, live score, energy percentage, visited district count, and timed bottom status banners.
- **Modal Overlays:** Implemented `drawOverlayBanner` modal screens for simulation pause states and final victory summaries upon securing all 5 districts.

### Build & Run Instructions
1. Compile all 5 source files using JDK: `javac Main.java Player.java NPC.java BuildingInfo.java GamePanel.java`
2. Launch the Cyber City simulation window: `java Main`

### Controls Reference
- **Move Agent:** `W / A / S / D` or `Arrow Keys`
- **Sprint Boost:** Hold `Shift` while moving (consumes energy)
- **Interact with Building / NPC:** Press `E` when highlighted within proximity range
- **Pause / Resume Simulation:** Press `P`
- **Reset Cyber City World:** Press `R`

### Gameplay Objective
- Explore Cyber City and interact with unlocked districts to earn score points and recharge energy.
- Speak with patrolling cyber-citizens to uncover district clues and earn extra intel bonuses.
- Accumulate enough score points to unlock the high-security **Nexus Citadel** mainframe.
- Visit and secure all 5 Cyber City districts to complete the mission.
- **Project Status:** Core 5-file Java Swing simulation complete, verified, and documented.
- **Project Status:** Core 5-file Java Swing simulation complete, verified, and documented.
