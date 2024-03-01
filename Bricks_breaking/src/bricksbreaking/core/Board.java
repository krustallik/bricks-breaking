package bricksbreaking.core;
import java.util.Random;

public class Board {
    private static final BricksColor[] COLORS = {BricksColor.RED, BricksColor.YELLOW, BricksColor.BLUE};
    private Brick[][] board;
    private int rowCount;
    private int columnCount;
    private int columnCountCopy;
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
        columnCountCopy = columnCount;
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


    public void removeBrickGroup(int x, int y) {
        BricksColor color = board[x][y].getColor();
        removeNeighboursBricks(x, y, color);
        fallingBricks();
        collapseColumnsIfNeeded();

    }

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

    private void fallingBricks() {   //falling of ours bricks when under them is space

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




    private boolean isColumnEmpty(int columnIndex) {
        System.out.println("isColumnEmpty");
        for (int i = 0; i < board.length; i++) {
            if (board[i][columnIndex].getBrickState() != BrickState.BROKEN) {
                return false; // Найден неразрушенный кирпич, колонка не пустая
            }
        }
        return true; // Вся колонка пустая
    }


    private void collapseColumnsIfNeeded() {
        System.out.println("collapseColumnsIfNeeded");
        boolean columnsShifted;
        do {
            columnsShifted = false; // Предполагаем, что сдвигов не будет
            for (int j = 0; j < columnCountCopy; j++) { // Убираем "- 1" для проверки всех колонок, включая последнюю
                if (isColumnEmpty(j)) {
                    shiftColumnsLeft(j);
                    columnsShifted = true; // Был выполнен сдвиг
                    break; // Выходим из цикла, чтобы начать проверку сначала после каждого сдвига
                }
            }
        } while (columnsShifted); // Повторяем, пока есть сдвиги
    }


    private void shiftColumnsLeft(int emptyColumnIndex) {
        System.out.println("shiftColumnsLeft");
        for (int j = emptyColumnIndex; j < columnCountCopy - 1; j++) {
            for (int i = 0; i < board.length; i++) {
                board[i][j] = board[i][j + 1]; // Сдвигаем колонку на одну позицию влево
            }
        }
        for (int i = 0; i < board.length; i++) {
            board[i][columnCountCopy - 1] = new Brick(BrickState.BROKEN); // Заполняем "последнюю" колонку пустыми кирпичами
        }
        columnCountCopy--; // Уменьшаем счётчик колонок, так как одна "исчезла" после сдвига
    }



    public boolean isBoardClean() {
        for (int i = 0; i < columnCountCopy; i++) { // Используем columnCountCopy
            if (board[board.length - 1][i].getBrickState() == BrickState.INTACT) {
                return false;
            }
        }
        return true;
    }





}
