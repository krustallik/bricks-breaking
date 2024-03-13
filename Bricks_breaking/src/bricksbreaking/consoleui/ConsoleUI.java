package bricksbreaking.consoleui;

import bricksbreaking.core.Board;
import bricksbreaking.core.BrickState;
import bricksbreaking.core.GameState;
import bricksbreaking.core.Player;

import java.util.InputMismatchException;

import java.util.Scanner;
public class ConsoleUI {

    private Player player = new Player(5);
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

        System.out.println("You lose!");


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
        System.out.println("Lives:" + player.getLives() + "\n");
    }

    private void printBoard(){
        printNumbers();//printing numbers on the top of our board
        System.out.println();

        for (int row = 0; row< board.getRowCount();row++){
            if (row < 9) {
                System.out.print((row+1)+" |");//printing walls and numbers near them
            }
            else{
                System.out.print((row+1)+"|");//printing walls and numbers near them
            }

            for (int col = 0; col<board.getColumnCount();col++){
                printBrick(row,col);//print one brick with rigth color

            }
            System.out.print("| "+(row+1)); //printing walls and numbers near them
            System.out.println();
        }
        printNumbers();//printing numbers on the bottom of our board
        System.out.println();
    }

    private void input(){
        System.out.println("Enter row and column separated by a space: ");
        String input = scanner.nextLine(); // Reads the entire line
        String[] parts = input.split(" "); // Splits the input string into parts

        // Check if input format is correct
        if(parts.length != 2) {
            System.out.println("Incorrect input format. Please enter row and column separated by a space.");
            input();
            return;
        }

        int row, column;
        try {
            row = Integer.parseInt(parts[0]) - 1; // Parse row and adjust for 0-indexing
            column = Integer.parseInt(parts[1]) - 1; // Parse column and adjust for 0-indexing
        } catch(NumberFormatException e) {
            System.out.println("Incorrect input. Please ensure you enter numbers.");
            input();
            return;
        }

        // Check if the row and column are within the valid range
        if(row < 0 || row >= board.getRowCount() || column < 0 || column >= board.getColumnCount()){
            System.out.println("Incorrect input. The row or column is out of range.");
            input();
            return;
        }

        // Check if the selected brick is in a BROKEN state
        if(board.getBrick(row, column).getBrickState() == BrickState.BROKEN){
            System.out.println("Incorrect input. The selected brick is broken.");
            input();
            return;
        }

        boolean temp = board.removeBrickGroup(row, column);
        if(!temp){
            player.setLives(player.getLives()-1);
            if(player.getLives()==0){
                board.setState(GameState.LOST);
            }
        }

        if(board.isBoardClean()){ // Check if the board is cleared
            System.out.println("The board is cleared, generating a new one...");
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
        while (true) { //endless cycle while correct input wasn't wrote
            System.out.print("Enter row count in diapason <4-13>: ");
            try {
                int row = scanner.nextInt();
                if (row >= 4 && row <= 13) {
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
        while (true) { //endless cycle while correct input wasn't wrote
            System.out.print("Enter column count in diapason <4-13>: ");
            try {
                int column = scanner.nextInt();
                if (column >= 4 && column <= 13) {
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

    private void printBrick(int i,int j){
        if (board.getBrick(i, j).getBrickState() == BrickState.BROKEN) {
            System.out.print("   "); // print space when brick is BROKEN
        } else {
            // if brick isn't broken then we choose color to print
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

}

