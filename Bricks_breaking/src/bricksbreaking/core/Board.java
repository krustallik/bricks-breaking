package bricksbreaking.core;
import java.util.Random;

public class Board {
    private static final BrickColor[] COLORS = {BrickColor.RED, BrickColor.YELLOW, BrickColor.BLUE};
    public final Brick[][] board;
    private final int rowCount;
    private final int columnCount;
    private int start_index;
    private int end_index;
    private boolean shiftLeft = true;
    private int points = 0;
    private GameState state = GameState.PLAYING;

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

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
    public void setBrickBroken(int i, int j){
        board[i][j]=new BrokenBrick();
    }

    public GameState getState() {
        return state;
    }

    public void setState(GameState state) {
        this.state = state;
    }

    //constructor
    public Board(int rowCount, int columnCount) {
        this.rowCount = rowCount;
        this.columnCount = columnCount;
        board = new Brick[rowCount][columnCount];
        generateBricks();
        end_index = columnCount-1;
        start_index=0;
    }


    //generating board
    public void generateBricks() {
        Random random = new Random();
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                BrickColor color = COLORS[random.nextInt(COLORS.length)];
                board[row][col] = new Brick(color);
            }
        }
    }

    //function which remove group of bricks on players turn and if is needed to move bricks
    public boolean removeBrickGroup(int row, int col) {
        BrickColor color = board[row][col].getColor();
        boolean temp = removeNeighboursBricks(row, col, color);
        fallingBricks();
        shiftColumnsIfNeeded();
        return temp;

    }

    //function for deleting group of bricks
    private boolean removeNeighboursBricks(int row, int col, BrickColor color) {
        boolean removed = false;

        board[row][col] = new BrokenBrick();  //current brick will be broken
        points +=10;
        System.out.println("remove current");

        // deleting upper brick
        if (row > 0 && board[row - 1][col].getColor() == color && board[row - 1][col].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(row - 1, col, color);
            System.out.println("remove up");
            removed = true;
        }

        // deleting bottom brick
        if (row < board.length - 1 && board[row + 1][col].getColor() == color && board[row + 1][col].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(row + 1, col, color);
            System.out.println("remove down");
            removed = true;
        }

        // deleting left brick
        if (col > 0 && board[row][col - 1].getColor() == color && board[row][col - 1].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(row, col - 1, color);
            System.out.println("remove left");
            removed = true;
        }

        // deleting bottom right
        if (col < board[0].length - 1 && board[row][col + 1].getColor() == color && board[row][col + 1].getBrickState() != BrickState.BROKEN) {
            removeNeighboursBricks(row, col + 1, color);
            System.out.println("remove right");
            removed = true;
        }

        return removed;
    }

    public void fallingBricks() {   //falling of ours bricks when under them is space(BROKEN brick)

        for (int row = board.length - 2; row >= 0; row--) {   // start before the last one line
            for (int col = 0; col < board[0].length; col++) {

                if (board[row][col].getBrickState() == BrickState.INTACT) {   // if brick is INTACT

                    int bottomRow = row + 1;
                    while (bottomRow < board.length && board[bottomRow][col].getBrickState() == BrickState.BROKEN) {   // if is possible to put brick down
                        // put brick on the bottom position
                        board[bottomRow][col] = board[bottomRow - 1][col];
                        board[bottomRow - 1][col] = new BrokenBrick(); // Replace with BrokenBrick
                        bottomRow++;
                        System.out.println("falling");
                    }
                }

            }
        }
    }



    //function for checking if all the column have only BROKEN bricks
    private boolean isColumnEmpty(int columnIndex) {
        for (int row = 0; row < board.length; row++) { //check only bottom brick because all upper bricks must fall
            if (board[row][columnIndex].getBrickState() != BrickState.BROKEN) {
                return false; // exist not BROKEN bricks => not empty column
            }
        }
        return true; // all column is empty(BROKEN)
    }

    //Function for checking if shifted is needed
    public void shiftColumnsIfNeeded() {
        boolean columnsShifted;

        do {
            columnsShifted = false;
            for (int col = start_index; col <= end_index; col++) { //looking only in diapason were are bricks
                if (isColumnEmpty(col)) {//if [j] column is empty we shift our bricks(one time to the left side and one to the right side)
                    if (shiftLeft) {
                        shiftColumnsLeft(col);
                        shiftLeft = false;
                    } else {
                        shiftColumnsRight(col);
                        shiftLeft = true;
                    }
                    columnsShifted = true; // was shifting
                    break;
                }
            }
        } while (columnsShifted); // while there are ways to shift bricks
    }



    private void shiftColumnsLeft(int emptyColumnIndex) {
        for (int col = emptyColumnIndex; col <= end_index - 1; col++) {
            for (int row = 0; row < board.length; row++) {
                board[row][col] = board[row][col + 1];
            }
        }
        for (int i = 0; i < board.length; i++) {
            board[i][end_index ] = new BrokenBrick(); // Fill with BrokenBrick
        }
        end_index--;
    }

    private void shiftColumnsRight(int emptyColumnIndex) {
        for (int col = emptyColumnIndex; col > start_index; col--) {
            for (int row = 0; row < board.length; row++) {
                board[row][col] = board[row][col - 1];
            }
        }
        for (int i = 0; i < board.length; i++) {
            board[i][start_index] = new BrokenBrick(); // Fill with BrokenBrick
        }
        start_index++;
    }


    public boolean isBoardClean() {
        for (int col = 0; col < columnCount; col++) {
            if (board[board.length - 1][col].getBrickState() == BrickState.INTACT) {
                return false;
            }
        }
        return true;
    }

    public void createNewBrick(int row,int col, BrickColor color){
        board[row][col] = new Brick(color);
    }

}
