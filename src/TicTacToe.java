import java.awt.EventQueue;
import java.io.IOException;

/**
 * Represents a Tic Tac Toe Game
 * X starts
 * O responds
 *
 * Project work
 * Programming 1
 * winter semester 2026/27
 *
 */
public class TicTacToe {

    // constants and attributes
    public static final int PLAYER_X = 1;
    public static final int PLAYER_O = -1;
    public static final int EMPTY = 0;
    public static final int DRAW = 2;
    public static final int UNDECIDED = 3;
    private static final int[][] WINNING_LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
        {0, 4, 8}, {2, 4, 6}
    };

    private final int[] board = new int[9];
    private boolean gameOver;
    private int currentPlayer = PLAYER_X;
    private int movesPlayed;
    private boolean computerEnabled;
    private final Board view;
    private final ComputerPlayer computer = new ComputerPlayer();

    /**
     * Realize a move
     */
    public boolean makeMove(int position) {
        // TODO Task 2a and 3
        // Check the index first so an invalid click never reads outside the board.
        if (position < 0 || position >= board.length || gameOver || board[position] != EMPTY) {
            return false;
        }

        // Save the move in the board array and show the same mark on screen.
        board[position] = currentPlayer;
        view.setCell(position, currentPlayer);
        movesPlayed++;

        // Check the result before handing the turn to the opponent.
        gameOver = isGameFinished() != UNDECIDED;
        if (!gameOver) {
            currentPlayer = getOpponent(currentPlayer);
        }

        updateTitle();
        // In computer mode, let the computer make O's move.
        if (computerEnabled && !gameOver && currentPlayer == PLAYER_O) {
            int computerMove = computer.bestMove(this);
            if (computerMove != -1) {
                makeMove(computerMove);
            }
        }

        return true;

    }

    /**
     * check game over
     * */
    public int isGameFinished() {
        return isGameFinished(board);
    }
        // Todo task 2b
    static int isGameFinished(int[] cells) {
        for (int[] line : WINNING_LINES) {
            // Add the marks in this row, column or diagonal.
            int sum = cells[line[0]] + cells[line[1]] + cells[line[2]];

            // Three Xs sum to 3. Three Os sum to -3.
            if (sum == 3 * PLAYER_X) {
                return PLAYER_X;
            }
            if (sum == 3 * PLAYER_O) {
                return PLAYER_O;
            }
        }

        // With no winner, an empty square means play can continue.
        for (int cell : cells) {
            if (cell == EMPTY) {
                return UNDECIDED;
            }
        }

        // Every square is taken and none of the eight lines has a winner.
        return DRAW;
    }

    /**
     * save a game state
     */
    public void saveGame(String filename) throws IOException {
        // TODO Task 4
        // Save the nine squares in order so their positions can be restored.
        TicTacToeFileIO.save(filename, board);
    }

    /**
     * load a game state
     */
    public void loadGame(String filename) throws IOException {
        // TODO Task 4
        // Read and check the file before clearing the current game.

        int[] loaded = TicTacToeFileIO.load(filename);
        view.clear();
        int xCount=0;
        int oCount=0;
        // Restore each square and count the moves needed to work out whose turn is next.
        for (int i=0; i<board.length;i++){
            board[i]=loaded[i];
            if (loaded[i]== PLAYER_X) xCount++;
            if (loaded[i]==PLAYER_O) oCount++;
            if (loaded[i] !=EMPTY) view.setCell(i,loaded[i]);
        }
        movesPlayed = xCount + oCount;
        // X starts. Equal counts mean X is next, and one extra X means O is next.
        currentPlayer = (xCount == oCount) ? PLAYER_X : PLAYER_O;
        gameOver = isGameFinished() != UNDECIDED;

        updateTitle();

        // If the saved board leaves O to play, the computer takes its turn now.
        if (computerEnabled && !gameOver && currentPlayer == PLAYER_O) {
            int move = computer.bestMove(this);
            if (move != -1) makeMove(move);
        }



    }

    /******************************************************/
    /***** No changes necessary from this point onward ****/
    /******************************************************/

    /** constructor */
    public TicTacToe() {
        view = new Board(this);
        view.setVisible(true);
        updateTitle();
    }

    /** useful getters */
    public int getCell(int position) {
        return board[position];
    }
    public int getCurrentPlayer() {
        return currentPlayer;
    }
    public int getOpponent(int player) {
        return -player;
    }

    /** start a new game */
    public void newGame() {
        java.util.Arrays.fill(board, EMPTY);
        currentPlayer = PLAYER_X;
        movesPlayed = 0;
        gameOver = false;
        view.clear();
        updateTitle();
    }

    /** switch computer mode */
    public void toggleComputer() {
        computerEnabled = !computerEnabled;
        newGame();
    }

    /** update the string above the fields */
    private void updateTitle() {
        String mode = computerEnabled ? "Human vs computer" : "Two players";
        int result = isGameFinished();
        String state;
        if (result == PLAYER_X || result == PLAYER_O) {
            state = result == PLAYER_X ? "X wins!" : "O wins!";
            // Check every line because the last move can complete two at once.
            for (int[] line : WINNING_LINES) {
                if (board[line[0]] == result && board[line[1]] == result && board[line[2]] == result) {
                    view.highlightLine(line);
                }
            }
        } else if (result == DRAW) {
            state = "The game is a draw.";
        } else {
            state = currentPlayer == PLAYER_X ? "X's turn" : "O's turn";
        }
        view.setTitle("Tic Tac Toe - " + mode);
        view.showStatus(state, computerEnabled);
    }

    /** the main method starts the game */
    public static void main(String[] args) {
        EventQueue.invokeLater(TicTacToe::new);
    }
}
