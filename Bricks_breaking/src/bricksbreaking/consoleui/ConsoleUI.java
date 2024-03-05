package bricksbreaking.consoleui;

import bricksbreaking.core.Board;
import bricksbreaking.core.BrickState;
import bricksbreaking.core.GameState;

import java.util.Scanner;
public class ConsoleUI {

    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED_BACKGROUND = "\u001B[41m";
    public static final String ANSI_BLUE_BACKGROUND = "\u001B[44m";
    public static final String ANSI_YELLOW_BACKGROUND = "\u001B[43m";
    private final Board board;
    private Scanner scanner = new Scanner(System.in);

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
                            System.out.print("\u001B[41m   " + "\u001B[0m"); // Красный фон
                            break;
                        case YELLOW:
                            System.out.print("\u001B[43m   " + "\u001B[0m"); // Желтый фон
                            break;
                        case BLUE:
                            System.out.print("\u001B[44m   " + "\u001B[0m"); // Синий фон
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

}

