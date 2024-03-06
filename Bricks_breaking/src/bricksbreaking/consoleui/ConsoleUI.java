package bricksbreaking.consoleui;

import bricksbreaking.core.Board;
import bricksbreaking.core.BrickState;
import bricksbreaking.core.GameState;
import java.util.InputMismatchException;

import java.util.Scanner;
public class ConsoleUI {

    private final Board board;
    private static final Scanner scanner = new Scanner(System.in);

    public ConsoleUI(Board board) {
        this.board = board;
    }

    public void play(){

        print();
        do {
            input();
            print();
        } while (board.getGameState() == GameState.PLAYING);
        //main loop

    }

    public static void printRules() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Instructions:");
        System.out.println("Destroy all the bricks by entering coordinates of them in groups of the same colour.");
        System.out.println("You need to use a magic wand if you want to remove a single brick.");
        System.out.println("You have only 5 magic wands and after using the last one game will end.");
        System.out.println("Press Enter to START...");

        // Wait for the user to press Enter
        scanner.nextLine();

        System.out.println("Game started!");
    }


    private void print() {
        printHeader();
        printBoard();
    }

    private void printHeader(){
        System.out.println("Game board:\n");
        //here will be Score lives_count
    }



    private void printBoard(){
        printNumbers();//printing numbers on the top of our board


        System.out.println();
        for (int i = 0; i< board.getRowCount();i++){
            if (i < 9) {
                System.out.print((i+1)+" |");//printing walls and numbers near them
            }
            else{
                System.out.print((i+1)+"|");//printing walls and numbers near them
            }



            for (int j = 0; j<board.getColumnCount();j++){
                if (board.getBrick(i, j).getBrickState() == BrickState.BROKEN) {
                    System.out.print("   "); // print space when brick is BROKEN
                } else {
                    // if brick isn't broken then we choose color to print with switch
                    switch (board.getBrick(i, j).getColor()) {
                        case RED:
                            System.out.print("\u001B[41m   " + "\u001B[0m"); // Red brick
                            break;
                        case YELLOW:
                            System.out.print("\u001B[43m   " + "\u001B[0m"); // yellow brick
                            break;
                        case BLUE:
                            System.out.print("\u001B[44m   " + "\u001B[0m"); // blue brick
                            break;
                        default:
                            System.out.print("   "); // space for default
                            break;
                    }
                }

            }
            System.out.print("| "+(i+1)); //printing walls and numbers near them
            System.out.println();
        }
        printNumbers();//printing numbers on the bottom of our board
        System.out.println();
    }

    private void input(){
        System.out.println("Enter row: ");
        int row = scanner.nextInt();
        row --;// decreasing input because indexes starts from 0

        if(row<0 || row> board.getRowCount()-1){//if diapason is wrong asking for another input
            System.out.println("Incorrect  input");
            input();
            return;
        }

        System.out.println("Enter column: ");
        int column = scanner.nextInt();
        column--; // decreasing input because indexes starts from 0

        if(column<0 || column> board.getRowCount()-1){//if diapason is wrong asking for another input
            System.out.println("Incorrect input");
            input();
            return;
        }
        //if on the coordinates is BROKEN brick the move isn't possible
        if(board.getBrick(row,column).getBrickState() == BrickState.BROKEN){
            System.out.println("Incorrect input");
        }

        board.removeBrickGroup(row,column);
        if(board.isBoardClean()){//if board is cleared than we make it full
            board.generateBricks();
        }

    }

    private void printNumbers(){
        System.out.print("   ");
        for(int j = 0; j<board.getColumnCount();j++){//printing numbers on the top of our board
            if(j< 9) {
                System.out.print(j + 1 + "  ");
            }
            else{
                System.out.print(j + 1 + " ");
            }
        }

    }

    public static int askForRowsCount() {
        while (true) {
            System.out.print("Enter row count in diapason <3-13>: ");
            try {
                int row = scanner.nextInt();
                if (row >= 3 && row <= 13) {
                    return row;
                } else {
                    System.out.println("Incorrect input; please enter a number between 3 and 13.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Incorrect input; please enter a valid integer.");
                scanner.next(); // Consume the invalid input
            }
        }
    }

    public static int askForColumnsCount() {
        while (true) {
            System.out.print("Enter column count in diapason <3-13>: ");
            try {
                int column = scanner.nextInt();
                if (column >= 3 && column <= 13) {
                    return column;
                } else {
                    System.out.println("Incorrect input; please enter a number between 3 and 13.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Incorrect input; please enter a valid integer.");
                scanner.next(); // Consume the invalid input
            }
        }
    }

}

