# Tic-Tac-Toe in Java

I completed this assignment for Programming 1 at HSWT. My professor provided the starter code, including the project structure, the basic Java Swing interface and the utility for reading, writing and validating saved games.

I completed the assigned methods for handling moves, checking wins and draws, controlling the computer opponent and connecting the game to the file utility. I also redesigned the interface and added a visual highlight for every winning line.

## One move, two winning lines

X has all four corners. O has all four edges. When X plays the last empty square in the center, both diagonals are complete.

<p align="center">
  <img src="demo/before.png" width="42%" alt="X has the corners and O has the edges. Only the center is empty.">
  &nbsp;&nbsp;
  <img src="demo/after.png" width="42%" alt="X wins in the center. The board highlights both diagonals.">
</p>

Finding one winning line is enough to decide who won. To show both diagonals, I checked all eight possible lines and stored each match in a list. The interface draws each line between the centers of the first and last squares so it stays aligned when the window changes size.

## Run the game

Use a desktop computer with a Java Development Kit (JDK). The project compiles with JDK 21 and uses only the Java standard library.

Open Terminal in the project folder that contains `src` and `demo`. Run these two commands.

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out TicTacToe
```

You can also open the project in a Java IDE, mark `src` as the source folder if needed, and run the `main` method in [TicTacToe.java](src/TicTacToe.java).

**Try the double win.** In two-player mode, click **Load game**, choose [demo/last-move.txt](demo/last-move.txt) and play the center square. Click **New game** to clear the board and both lines.

## How to play

- X plays first. Click an empty square to make a move.
- **Switch mode** starts a fresh game. Play against another person on the same computer or play X against the computer.
- The computer follows the strategy specified in the assignment. It takes a winning move if one is available. Otherwise, it blocks an immediate threat or chooses a random empty square.
- **Save game** records the nine squares in a text file. **Load game** checks the position and restores the correct turn. The current mode stays selected.

## What I worked on

| File | Starter code | My changes |
| --- | --- | --- |
| [Board.java](src/Board.java) | Swing window, board buttons and controls | Completed the display of X and O, restyled the board, made the save and load controls visible and added winning lines that clear on restart. |
| [TicTacToe.java](src/TicTacToe.java) | Board state, player constants and methods for starting a game and switching modes | Handled turns, checked results, connected saving and loading, and passed all winning lines to the board. |
| [ComputerPlayer.java](src/ComputerPlayer.java) | Method skeletons and a strategy specified in the assignment | Wrote the methods that check possible moves and choose a square. |
| [TicTacToeFileIO.java](src/TicTacToeFileIO.java) | Methods for saving, loading and validating positions | Adjusted the validation call so it checks the temporary board being tested. |
