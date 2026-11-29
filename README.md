# LLD-design-projects
A collection of Low-Level Design (LLD) projects implemented in Java to understand Object-Oriented Programming, SOLID principles, design patterns, and clean code practices through practical, real-world examples.

# Tic Tac Toe – Low-Level Design (LLD)

## 1. Overview

Tic Tac Toe is a console-based game developed using Java. The game is played on a 3×3 board where two players take turns placing their respective symbols (X and O).

The objective is to get three identical symbols in a horizontal, vertical, or diagonal direction.

This project focuses on applying Object-Oriented Programming (OOP) principles and designing a simple, maintainable, and extensible application.

## 2. Functional Requirements

- Initialize a 3×3 game board.
- Support two players.
- Assign a symbol (X or O) to each player.
- Allow players to make moves by providing row and column positions.
- Validate moves before placing a symbol.
- Prevent players from selecting an already occupied cell.
- Switch turns after every valid move.
- Detect a winning condition.
- Detect a draw when all cells are occupied and no player wins.
- Stop the game when a player wins or the game ends in a draw.

## 3. Technology Stack

- **Programming Language:** Java
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA
- **Concepts:** OOP, Encapsulation, Composition, Enums

## 4. Project Structure

```text
TTT/
├── src/
│   └── main/
│       └── java/
│           └── org/example/
│               ├── Main.java
│               ├── Game.java
│               ├── Board.java
│               ├── Player.java
│               ├── Move.java
│               └── enums/
│                   ├── CellType.java
│                   ├── PlayerKind.java
│                   ├── PlayerType.java
│                   ├── StateType.java
│                   ├── MoveValidity.java
│                   └── TurnType.java
├── pom.xml
└── README.md
```

## 5. Class Responsibilities

### Main
- Acts as the entry point of the application.
- Creates player objects and initializes the game.
- Handles console input and output.
- Accepts row and column values from players.

### Game
- Coordinates the overall game flow.
- Maintains the current player and game state.
- Processes player moves.
- Switches turns after valid moves.
- Checks whether the game has finished.

### Board
- Initializes and maintains the 3×3 board.
- Validates whether a cell is available.
- Places the player's symbol on the board.
- Checks rows, columns, and diagonals for a winner.
- Checks whether the board is full.

### Player
- Represents an individual player.
- Maintains player information such as name, symbol, and player type.

### Move
- Encapsulates the information related to a player's move.
- Associates the player with the selected row and column.

## 6. Enums

| Enum | Responsibility |
|---|---|
| CellType | Represents EMPTY, X, and O cells |
| PlayerKind | Represents the player's symbol (X or O) |
| PlayerType | Identifies HUMAN or COMPUTER |
| StateType | Represents X_WIN, O_WIN, TIE, or IN_PROGRESS |
| MoveValidity | Represents move validation results |
| TurnType | Represents turn-related information |

## 7. Game Flow

1. Initialize the game board.
2. Create two players and assign their symbols.
3. Select the starting player.
4. Display the current board.
5. Ask the current player to enter row and column.
6. Validate the move.
7. If invalid, ask the same player to enter another move.
8. If valid, place the player's symbol.
9. Check whether the player has won.
10. If there is no winner, check whether the board is full.
11. If neither condition is met, switch the player's turn.
12. Continue until a player wins or the game ends in a draw.

## 8. Winning Conditions

A player wins when they successfully place three identical symbols in any of these eight combinations:

- 3 horizontal rows
- 3 vertical columns
- 2 diagonals

## 9. Object-Oriented Design Principles

This project demonstrates:

- **Encapsulation:** Classes maintain their own data and expose operations through methods.
- **Abstraction:** Game, Board, Player, and Move represent separate concepts.
- **Composition:** Game coordinates and uses Board and Player objects.
- **Separation of Responsibilities:** Each class has a distinct responsibility.

## 10. Future Enhancements

- Implement an actual Computer Player using an AI algorithm.
- Introduce a configurable board size.
- Add a Player interface to support different player implementations.
- Introduce a strategy pattern for different computer-playing strategies.
- Add unit tests using JUnit.
- Support multiple game modes.

## 11. How to Run

1. Clone the repository.
2. Open the `TTT` project in IntelliJ IDEA.
3. Ensure Java and Maven are configured.
4. Run `Main.java`.
5. Follow the console instructions to play the game.

---

**Learning Objective:** Understand how to translate a simple real-world problem into Java classes, define responsibilities, manage interactions between objects, and apply fundamental OOP principles.