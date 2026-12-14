<h1 align="center">Number Guessing Game</h1>

<p align="center">
  A simple Java console game where the computer generates a secret number and the player tries to guess it.<br>
  It also includes a computer guessing mode using <strong>Binary Search</strong> and a session statistics system.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?logo=openjdk" alt="Java 25">
  <img src="https://img.shields.io/badge/IDE-Eclipse-2C2255?logo=eclipseide" alt="Eclipse">
</p>

---

## Features

- **Play** – Guess the secret number based on the selected difficulty.
- **Computer Plays** – The computer guesses a secret number using Binary Search.
- **Statistics** – View game results and performance during the session.

## Difficulty Levels

| Level  | Range  | Attempts |
|--------|--------|:--------:|
| Easy   | 1–50   | 10       |
| Medium | 1–100  | 5        |
| Hard   | 1–1000 | 10       |

## Game Hints

After each guess the game replies with one of these messages (shown in Portuguese in the console):

| Message                | Meaning           |
|------------------------|-------------------|
| `Numero muito baixo!`  | Number too low!   |
| `Numero muito alto`    | Number too high!  |
| `Voce venceu!`         | You won!          |

## Statistics

The game tracks, for the current session:

- Total games played
- Games won
- Win and loss rates
- Guesses above and below the secret number

## Requirements

- Java JDK 25
- Java module system (`module-info.java`)
- Eclipse IDE (optional)

## How to Run

**Compile**

```bash
javac -d bin src/module-info.java src/number_guess_game/*.java
```

**Run**

```bash
java -p bin -m number_guess_game/number_guess_game.Main
```

## Project Structure

```text
number_guess_game/
├── src/
│   ├── module-info.java
│   └── number_guess_game/
│       ├── Game.java
│       └── Main.java
├── .settings/
├── .classpath
├── .project
└── README.md
```

## Concepts Practiced

- Conditional statements and loops
- Random number generation
- Methods and code organization
- User input handling
- Binary Search algorithm
- Basic statistics and data tracking

---

<p align="center"><strong>Developed with Java.</strong></p>
