package test.core;

import sk.tuke.bricksbreaking.core.Board;
import sk.tuke.bricksbreaking.core.BrickState;
import sk.tuke.bricksbreaking.core.BrickColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static sk.tuke.bricksbreaking.core.BrickColor.*;
import static org.junit.jupiter.api.Assertions.*;


public class BoardTest {

    private Board board;
    private final int rowCount = 3;
    private final int columnCount = 3;

    @BeforeEach
    public void setUp() {
        // Initialize a new game board before each test
        board = new Board(rowCount, columnCount);
        // To control the test environment, we'll fill the board with BROKEN bricks to simulate an empty board,
        // then manually set specific bricks as needed for each test.
        for (int i = 0; i < rowCount; i++) {
            for (int j = 0; j < columnCount; j++) {
                board.setBrickBroken(i,j); // Assume Brick class has a method to set its state
            }
        }
    }

    @Test
    public void testRemoveBrickGroup() {
        // Setting up a controlled scenario with a specific group of bricks
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board.getBrick(i, j).setColor(RED); // Setting the color for a group of bricks
                board.getBrick(i, j).setBrickState(BrickState.INTACT); // Assuming method to set brick state
            }
        }

        board.removeBrickGroup(0, 0); // Removing a group of bricks

        // Checking if the bricks were correctly removed
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(BrickState.BROKEN, board.getBrick(i, j).getBrickState(), "The brick should have been removed.");
            }
        }
    }

    @Test
    public void testFallingBricks() {
        board.createNewBrick(0,0,RED);
        board.createNewBrick(1,0,BLUE);
        board.createNewBrick(2,0,RED);



        board.removeBrickGroup(1, 0);


        assertEquals(BrickColor.NONE, board.getBrick(0, 0).getColor(), "The brick at the original top position should have no color after falling.");
        assertEquals(BrickState.BROKEN, board.getBrick(0, 0).getBrickState(), "The brick at the original top position should be broken after falling.");
        //index 2 because function removeBrickGroup automatically use shifted function
        assertEquals(RED, board.getBrick(1, 1).getColor(), "The brick that fell into position (1,0) should be red.");
        assertEquals(BrickState.INTACT, board.getBrick(1, 1).getBrickState(), "The brick that fell into position (1,0) should be intact.");

    }


    @Test
    public void testShiftColumns() {
        // Creating a scenario where column shifting is necessary
        for (int i = 0; i < rowCount; i++) {
            board.getBrick(i, 0).setColor(RED); // Setting one column with bricks of the same color
            board.getBrick(i, 0).setBrickState(BrickState.INTACT);
        }
        board.removeBrickGroup(0, 0); // Removing an entire column of bricks

        // Checking if the columns were correctly shifted
        assertTrue(isColumnShifted(), "Columns were not correctly shifted after removing an empty column.");
    }

    private boolean isColumnShifted() {
        // Check if the first column is empty after shifting
        for (int i = 0; i < rowCount; i++) {
            if (board.getBrick(i, 0).getBrickState() != BrickState.BROKEN) {
                return false;
            }
        }
        return true;
    }
}