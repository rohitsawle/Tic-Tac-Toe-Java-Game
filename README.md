# Tic-Tac-Toe (Java Swing)

A simple **Tic-Tac-Toe** game built using **Java Swing (AWT + Swing GUI components)**.
This project lets two players (X and O) play against each other on a 3×3 grid. It includes a **restart button**, a **scoreboard**, and a custom **“loser starts next” rule**.

---

## 🎮 Features

* **2-player gameplay** (X vs O).
* Detects **wins, ties**, and ends the game automatically.
* **Restart button** to play multiple rounds without restarting the app.
* **Scoreboard** to track:

    * X’s wins
    * O’s wins
    * Number of ties
* Custom rule: **The loser of the previous round starts first in the next round.**

    * If X wins → O starts next.
    * If O wins → X starts next.
    * If it’s a tie → the same player starts again.

---

## 🛠️ Requirements

* Java **JDK 8+**
* No external libraries needed (uses only AWT & Swing).

---

## 📝 How to Play

1. The game starts with **Player X** in the first round.
2. Players take turns clicking empty tiles to mark their symbol (`X` or `O`).
3. The game ends when:

    * A player gets **3 in a row** (horizontal, vertical, diagonal), or
    * The grid is full (**tie**).
4. After a game:

    * Click **Restart** to reset the board.
    * The **scoreboard** updates automatically.
    * **Loser of the last game goes first in the new round** (if tied, starter remains the same).
