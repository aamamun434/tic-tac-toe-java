# Tic-Tac-Toe in Java

A desktop game built with Java Swing. Play against a friend on the same computer or switch to a computer opponent. You can save the board and pick up the game later.

## One move, two winning lines

X has all four corners. O has all four edges. The center is the last empty square. When X plays there, both diagonals light up.

<p align="center">
  <img src="demo/before.png" width="42%" alt="X has the corners and O has the edges. Only the center is empty.">
  &nbsp;&nbsp;
  <img src="demo/after.png" width="42%" alt="X wins with the center square. Both diagonals are highlighted.">
</p>

To decide who won, the game can stop at the first matching line. To draw the result, the interface needs every matching line. I used a list to keep them all and drew each one between the centers of the first and last buttons. That keeps the lines aligned when the window changes size.

## Run the game

Use a desktop computer with a Java Development Kit (JDK). The project compiles with JDK 21 and uses only the Java standard library.

From the project folder in Terminal, run these two commands.

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out TicTacToe
```

You can also open the folder in a Java IDE, mark `src` as the source folder if needed, and run the `main` method in [TicTacToe.java](src/TicTacToe.java).

**Try the double win.** In two-player mode, click **Load game**, choose [demo/last-move.txt](demo/last-move.txt), and click the center square. Click **New game** to clear the board and both lines.

## How to play

- X plays first. Click an empty square to make a move.
- **Switch mode** starts a fresh game. In computer mode, you play X. The computer plays O.
- The computer takes an immediate win if possible. Otherwise it blocks an immediate threat or chooses a random empty square.
- **Save game** records the nine squares in a text file. **Load game** checks the position and works out whose turn comes next. The current mode stays selected.

## My contribution

I completed this project for Programming 1 at HSWT. The course supplied a starter framework with a basic Swing board, a game skeleton and a file utility. I completed the move and result checks, wrote the computer's strategy, connected saving and loading to the game, and redesigned the interface. I also added the winning lines and made sure they clear on restart.

| File | Responsibility |
| --- | --- |
| [TicTacToe.java](src/TicTacToe.java) | Starts the game, tracks turns, checks results and restores saved positions. |
| [Board.java](src/Board.java) | Handles clicks, lays out the grid and draws winning lines. |
| [ComputerPlayer.java](src/ComputerPlayer.java) | Tries moves on a copy of the board and chooses a legal square. |
| [TicTacToeFileIO.java](src/TicTacToeFileIO.java) | Reads and writes saved positions and checks whether a game could reach them. |
