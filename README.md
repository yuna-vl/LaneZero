<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img src="https://img.shields.io/badge/Java%20Swing-Game%20Engine-blue?style=for-the-badge">
  <img src="https://img.shields.io/badge/Java2D-Graphics-green?style=for-the-badge">
  <img src="https://img.shields.io/badge/60%20FPS-Real%20Time-red?style=for-the-badge">
  <img src="https://img.shields.io/badge/MIT-License-black?style=for-the-badge">
</p>

# 🏎️ LaneZero

> A modern **2D Arcade Racing Game** built entirely with **Java Swing** and **Java2D**, featuring intelligent traffic AI, procedural gameplay, power-ups, garage upgrades, particle effects, retro audio, and an endless arcade racing experience.

---

# 🎮 Overview

LaneZero is a desktop arcade racing game inspired by classic endless highway racers.

Players must survive increasingly difficult traffic, collect coins, unlock upgrades, activate power-ups, and achieve the highest score while avoiding collisions.

The project demonstrates real-time rendering, game-loop architecture, object-oriented programming, collision detection, AI, resource management, and Java desktop development.

---

# ✨ Features :

| Feature | Description |
|----------|-------------|
| 🚗 Endless Racing | Infinite highway gameplay |
| 🚦 Smart Traffic AI | Lane-based enemy vehicles |
| ⚡ Nitro Boost | Temporary speed increase |
| 🛡 Shield | Crash protection |
| 🪙 Coin Collection | Progression and upgrades |
| 🔧 Garage | Engine, Handling & Armor upgrades |
| 🌧 Dynamic Weather | Rain, fog and day/night |
| 💥 Particle Effects | Smoke, sparks, explosions |
| 🎵 Retro Audio | Engine sounds & chiptune music |
| 🏆 Leaderboard | Persistent top 10 scores |
| 📸 Screenshot | F12 saves gameplay |

---

# 🏗 Architecture

```text
Player Input
      │
      ▼
Input Manager
      │
      ▼
Game Loop (60 FPS)
      │
 ┌─────────────┐
 │             │
 ▼             ▼
Update      Render
 │             │
 ▼             ▼
Traffic AI  Java2D
 │             │
 ▼             ▼
Collision  Particles
 │             │
 └──────┬──────┘
        ▼
 HUD & Score
        │
        ▼
 Game State
```

---

# 📂 Project Structure

```text
LaneZero
│
├── Racing.java
├── GamePanel.java
├── Player.java
├── EnemyCar.java
├── Road.java
├── HUD.java
├── Particle.java
├── PowerUp.java
├── ResourceManager.java
├── SoundManager.java
├── ScoreManager.java
├── InputManager.java
├── GameState.java
├── assets/
├── images/
├── sounds/
└── README.md
```

---

# 🎮 Controls

| Key | Action |
|-----|--------|
| W / ↑ | Accelerate |
| S / ↓ | Brake |
| A / ← | Move Left |
| D / → | Move Right |
| SPACE | Nitro |
| ESC | Pause |
| M | Mute |
| F12 | Screenshot |

---

# ⚙️ Technology Stack

- Java 17+
- Java Swing
- Java2D
- Graphics2D
- OOP
- Event Handling
- Collision Detection
- Multithreading
- File Handling

---

# 🚀 Installation

## Clone

```bash
git clone https://github.com/yuna-vl/LaneZero.git
```

## Enter Project

```bash
cd LaneZero
```

## Compile

```bash
javac *.java
```

## Run

```bash
java Racing
```

---

# 📦 Download & Install (Standalone Desktop App)

Pre-built installers with a bundled Java runtime (no separate Java installation required) are published on **GitHub Releases**:

- **macOS:** Download `LaneZero.dmg`, open it, and drag **LaneZero.app** to **Applications** (or download `LaneZero-macOS-app.zip`). Double-click **LaneZero** to play.
- **Windows:** Download and run `LaneZero-Setup.exe` to install **LaneZero** with Start Menu and Desktop shortcuts.

### User Data (High Scores & Screenshots)
High scores (`highscore.txt`) and `F12` screenshots (`screenshot.png`) are saved in your OS user-data directory:
- **macOS:** `~/Library/Application Support/LaneZero/`
- **Windows:** `%APPDATA%\LaneZero\`
- **Linux:** `~/.local/share/LaneZero/`

---

# 🛠 Building & Releasing Installers

### Build Locally (macOS, JDK 17+)
```bash
mkdir -p build/classes build/input dist
javac -d build/classes *.java
cp arrow.png car_mask.png race1.png race2.png startScreen.png timer.png assets/LaneZero.png build/classes/
jar --create --file build/input/LaneZero.jar --main-class Racing -C build/classes .

jpackage --type app-image --name LaneZero --app-version 1.0.0 --input build/input --main-jar LaneZero.jar --main-class Racing --icon assets/LaneZero.icns --mac-package-name LaneZero --dest dist
jpackage --type dmg --name LaneZero --app-version 1.0.0 --app-image dist/LaneZero.app --dest dist
```

### Automated GitHub Releases
Push a version tag (or run **Build and Release LaneZero** manually via GitHub Actions `workflow_dispatch`):
```bash
git tag v1.0.0
git push origin v1.0.0
```
GitHub Actions builds `LaneZero.dmg`, `LaneZero-macOS-app.zip`, and `LaneZero-Setup.exe` on `macos-latest` and `windows-latest` and publishes them to the GitHub Release.

---

# 📈 Gameplay Progression

- Collect Coins
- Upgrade Garage
- Unlock Better Performance
- Beat High Scores
- Survive Increasing Traffic
- Master Power-Ups

---

# 🔮 Roadmap

- [ ] Online Leaderboards
- [ ] Multiplayer
- [ ] Controller Support
- [ ] New Maps
- [ ] More Cars
- [ ] Achievements
- [ ] Cloud Save
- [ ] Android Version

---

# 📊 Performance

- Stable 60 FPS
- Resource Preloading
- Double Buffering
- Object-Oriented Design
- Efficient Collision Detection

---

# 🤝 Contributing

Contributions, feature requests, and bug reports are welcome.

1. Fork the repository
2. Create a feature branch
3. Commit changes
4. Open a Pull Request

---

# 📜 License

Licensed under the MIT License.

---

# 👨‍💻 Author

**Maharishee Ambati**

- Java Development
- Game Development
- Artificial Intelligence
- Software Engineering

---

<p align="center">

⭐ If you like this project, consider giving it a **Star**.

Built with using Java.

</p>
