# Minesweeper CLI (Java)

A simple **command-line Minesweeper** game implemented in Java 17, designed with clean code, SOLID principles, and unit tests.  

---

## 📂 Project Structure

```
minesweeper/
├─ pom.xml                          # Maven build file
├─ README.md                        # Project documentation
├─ src/
│  ├─ main/java/com/example/minesweeper/
│  │  ├─ App.java                   # Entry point
│  │  ├─ Game.java                  # Game state & rules
│  │  ├─ domain/
│  │  │  ├─ Board.java              # Grid, mines, reveal/flood-fill logic
│  │  │  ├─ Cell.java               # Single cell state
│  │  │  └─ Position.java           # Row/col coordinates
│  │  ├─ io/
│  │  │  ├─ Cli.java                # Command-line interface & input handling
│  │  │  ├─ BoardRenderer.java      # Pretty-prints the board
│  │  │  └─ CoordinateParser.java   # Parses input like "A1" → (row, col)
│  └─ test/java/com/example/minesweeper/
│     ├─ BoardTest.java             # Board logic unit tests
│     ├─ CoordinateParserTest.java  # Parsing input tests
│     └─ WinLoseFlowTest.java       # Game win/lose flow tests
```

---

## ⚙️ Requirements

- **Java 21**
- **Maven 3.8+**
- Works on **Linux, macOS, or Windows**

---

## ▶️ Run the Game

From the project root:

```bash
mvn clean package -DskipTests
java -jar target/minesweeper-1.0.0.jar
```

---

## 🧪 Run Tests

```bash
mvn test
```

- Tests are implemented with **JUnit 5**.  
- They cover input parsing, adjacency counts, flood-fill revealing, and win/lose flow.

---

## 🎮 Gameplay

- At startup, enter:
  - **Grid size** (e.g., `4` → 4×4 grid).
  - **Number of mines** (up to 35% of total squares).
- Input moves like `A1`, `C3` (row letter + column number).
- **Win:** Reveal all safe squares.  
- **Lose:** Step on a mine.  

Example:

```
Welcome to Minesweeper!

Enter the size of the grid (e.g. 4 for a 4x4 grid): 
4
Enter the number of mines to place on the grid (maximum is 35% of the total squares): 
3

Here is your minefield:
  1 2 3 4
A _ _ _ _
B _ _ _ _
C _ _ _ _
D _ _ _ _

Select a square to reveal (e.g. A1): D4
This square contains 0 adjacent mines. 

Here is your updated minefield:
  1 2 3 4
A _ _ 2 0
B _ _ 2 0
C _ 2 1 0
D _ 1 0 0
```

---

## 📦 Packaging

To create a distributable zip of the project:

```bash
cd ..
zip -r minesweeper.zip minesweeper
```

---

✅ You’re ready to build, test, and play!  
