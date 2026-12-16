import java.util.Random;
/**
 * Realizes a computer player
 */
public class ComputerPlayer {
    private final Random random = new Random();

    /**
     * Return a winning cell or -1 if none exists.
     */
    public int winInOneMove(TicTacToe game, int player) {
        // TODO Task 3
        if (game.isGameFinished() != TicTacToe.UNDECIDED) {
            return -1;
        }
        // Copy the board so trying a move leaves the real game untouched.
        int[] cells = new int[9];
        for (int i = 0; i < cells.length; i++) {
            cells[i]=game.getCell(i);
        }
        for (int i=0; i<cells.length;i++){
            if (cells[i]==TicTacToe.EMPTY){
                cells[i]=player;
                int result=TicTacToe.isGameFinished(cells);
                // Undo the test move so the next square starts from the same board.
                cells[i]=TicTacToe.EMPTY;

                if (result==player){
                    return i;
                }
            }


    }
        return -1;
}


    /**
     * Return a legal cell, or -1 when the game is over.
     */
    public int bestMove(TicTacToe game) {
        // TODO Task 3
        if (game.isGameFinished()!=TicTacToe.UNDECIDED){
            return -1;
        }
        int player= game.getCurrentPlayer();

        // Take a winning move now if one is available.
        int winingMove=winInOneMove(game,player);
        if (winingMove!=-1) {
            return winingMove;
        }

        // Try the opponent's mark to find the square that needs blocking.
        int blockingMove=winInOneMove(game, game.getOpponent(player));
        if (blockingMove!=-1){
            return blockingMove;
        }
        // Collect the empty squares if neither player can win in one move.
        int[] emptyPositions=new int[9];
        int count=0;

        for (int i=0;i<emptyPositions.length;i++) {
            if (game.getCell(i) == TicTacToe.EMPTY) {
                emptyPositions[count] = i;
                count++;
            }
        }
        // Only the first count entries contain positions collected above.
        return emptyPositions[random.nextInt(count)];

    }

}
