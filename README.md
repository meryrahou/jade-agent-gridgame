# 🧠 JADE Grid Game — Multi-Agent Trail Race

A grid-based multi-agent game built with **JADE** (Java Agent DEvelopment Framework), in the style of *Colored Trails*. Player agents race toward their goals step by step, but each move costs a token of the tile's color. Agents without the right token can **negotiate trades** with others... or **betray** them.

## 🎮 How It Works

- `StartJADE` launches a JADE main container, a `MainAgent` (game manager + Swing GUI) and 4 `PlayerAgent`s.
- The board is a 7×5 grid of colored tiles (Red, Blue, Green, Yellow).
- Each player gets a start position, a goal position and 7 random color tokens.
- To move onto a tile, a player must spend a token matching the tile's color.
- If blocked, a player can ask another player for a token. The other player may send it or betray the deal (betrayal probability: 0.9 by default). Players prefer partners who betrayed them least, and reject proposals from a player who betrayed them twice.
- The game ends when a player reaches their goal, or in a draw when **every** player has been blocked for **3 turns in a row**.

Game settings (number of players, grid size, tokens per player, betrayal probability, blocked-turn limit, turn delay, emojis and colors) are in `src/GameConfig.java`.

## 📁 Project structure

```
src/
  StartJADE.java    entry point: starts the JADE runtime and the agents
  MainAgent.java    game manager: board setup, turns, win/draw detection
  PlayerAgent.java  player behaviour: moves, token requests, trades/betrayals
  GameGUI.java      Swing board view
  GameConfig.java   all game settings
  Case.java         grid cell
docs/reference/     my edits to a classmate's Colored Trails project, used as a reference (see its README)
```

## ⚙️ Prerequisites

- **Java 14 or later** (the code uses switch expressions; any current LTS such as 17 or 21 works)
- **JADE 4.6.0**: JADE is not on Maven/Gradle, so download it manually:
  1. Download JADE 4.6.0 from [https://jade.tilab.com/](https://jade.tilab.com/)
  2. Extract the archive
  3. Locate `jade/lib/jade.jar`

## 🧪 Run the Game

Run from the repository root, replacing `/path/to/jade` with your JADE folder.

**macOS / Linux**
```bash
javac -cp "/path/to/jade/lib/jade.jar" -d out src/*.java
java -cp "/path/to/jade/lib/jade.jar:out" StartJADE
```

**Windows (PowerShell)**
```powershell
javac -cp "C:\path\to\jade\lib\jade.jar" -d out src\*.java
java -cp "C:\path\to\jade\lib\jade.jar;out" StartJADE
```

The game window opens and the turns are also logged in the terminal.

## 💡 Ideas for Improvement

- Smarter negotiation logic
- Fair trading incentives (avoid betrayals?)
- RL behavior customization
- GUI scoreboard and history log

## Status

Course project (Colored Trails multi-agent assignment), May 2025. Complete.
