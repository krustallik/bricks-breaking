package bricksbreaking.core;
import java.util.Random;

public class Board {
    private static final BricksColor[] COLORS = {BricksColor.RED, BricksColor.YELLOW, BricksColor.BLUE};
    private final Brick[][] board;
    private final int rowCount;
    private final int columnCount;
    private int start_index;
    private int end_index;
    private boolean shiftLeft = true;
    private GameState state = GameState.PLAYING;

    public int getRowCount() {
        return rowCount;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public Brick getBrick(int x, int y) {
        return board[x][y];
    }

    public GameState getGameState() {
        return state;
    }

    //constructor
    public Board(int rowCount, int columnCount) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        board = new Brick[rowCount][columnCount];
        generateBricks();
        end_index = columnCount;
        start_index=0;
    }


    //generating board
    public void generateBricks() {
        Random random = new Random();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                BricksColor color = COLORS[random.nextInt(COLORS.length)];
                board[i][j] = new Brick(color);
            }
        }
    }

    //function which remove group of bricks on players turn and if is needed to move bricks
    public void removeBrickGroup(int x, int y) {
        BricksColor color = board[x][y].getColor();
        removeNeighboursBricks(x, y, color);
        fallingBricks();
        shiftColumnsIfNeeded();

    }

    //function for deleting group of bricks
    private void removeNeighboursBricks(int x, int y, BricksColor color) {

        board[x][y].setState(BrickState.BROKEN);  //current brick will be broken

        // deleting upper brick
        if (x > 0 && board[x - 1][y].getColor() == color && board[x - 1][y].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(x - 1, y, color);
        }

        // deleting bottom brick
        if (x < board.length - 1 && board[x + 1][y].getColor() == color && board[x + 1][y].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(x + 1, y, color);
        }

        // deleting left brick
        if (y > 0 && board[x][y - 1].getColor() == color && board[x][y - 1].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(x, y - 1, color);
        }

        // deleting bottom right
        if (y < board[0].length - 1 && board[x][y + 1].getColor() == color && board[x][y + 1].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(x, y + 1, color);
        }
    }

    private void fallingBricks() {   //falling of ours bricks when under them is space(BROKEN brick)

        for (int i = board.length - 2; i >= 0; i--) {   // start before the last one line
            for (int j = 0; j < board[0].length; j++) {

                if (board[i][j].getBrickState() == BrickState.INTACT) {   // if brick is INTACT

                    int k = i + 1;
                    while (k < board.length && board[k][j].getBrickState() == BrickState.BROKEN) {   // if is possible to put brick down
                        // put brick on the bottom position
                        board[k][j] = board[k - 1][j];
                        board[k - 1][j] = new Brick(BrickState.BROKEN);
                        k++;
                    }
                }
            }
        }
    }



    //function for checking if all the column have only BROKEN bricks
    private boolean isColumnEmpty(int columnIndex) {
        for (int i = 0; i < board.length; i++) { //check only bottom brick because all upper bricks must fall
            if (board[i][columnIndex].getBrickState() != BrickState.BROKEN) {
                return false; // exist not BROKEN bricks => not empty column
            }
        }
        return true; // all column is empty(BROKEN)
    }

    //Function for checking if shifted is needed
    private void shiftColumnsIfNeeded() {
        boolean columnsShifted;

        do {
            columnsShifted = false;
            for (int j = start_index; j < end_index; j++) { //looking only in diapason were are bricks
                if (isColumnEmpty(j)) {//if [j] column is empty we shift our bricks(one time to the left side and one to the right side)
                    if (shiftLeft) {
                        shiftColumnsLeft(j);
                        shiftLeft = false;
                    } else {
                        shiftColumnsRight(j);
                        shiftLeft = true;
                    }
                    columnsShifted = true; // was shifting
                    break;
                }
            }
        } while (columnsShifted); // while there are ways to shift bricks
    }



    private void shiftColumnsLeft(int emptyColumnIndex) {
        // shifting all column which are on the right side from the empty column
        for (int j = emptyColumnIndex; j < end_index - 1; j++) {
            for (int i = 0; i < board.length; i++) {
                board[i][j] = board[i][j + 1];
            }
        }
        // after shifting we are deleting the last column
        for (int i = 0; i < board.length; i++) {
            board[i][end_index -1] = new Brick(BrickState.BROKEN);
        }
        end_index--; // decreasing end_index because we shift our bricks on 1 position left
    }

    private void shiftColumnsRight(int emptyColumnIndex) {
        System.out.println("shiftColumnsRight");
        // // shifting all column which are on the left side from the empty column
        for (int j = emptyColumnIndex; j > start_index; j--) {
            for (int i = 0; i < board.length; i++) {
                board[i][j] = board[i][j - 1];
            }
        }
        // after shifting we are deleting the first column
        for (int i = 0; i < board.length; i++) {
            board[i][start_index] = new Brick(BrickState.BROKEN);
        }
        start_index++; // increasing start_index because we shift our bricks on 1 position right
    }


    public boolean isBoardClean() {
        for (int i = 0; i < columnCount; i++) {
            if (board[board.length - 1][i].getBrickState() == BrickState.INTACT) {
                return false;
            }
        }
        return true;
    }

}
