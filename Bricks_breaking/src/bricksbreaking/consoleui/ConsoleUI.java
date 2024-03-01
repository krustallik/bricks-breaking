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
        System.out.print("   ");
        for(int j = 0; j<board.getColumnCount();j++){
            System.out.print(j+1 +" ");
        }

        System.out.println();
        for (int i = 0; i< board.getRowCount();i++){
            System.out.print((i+1)+" |");


            for (int j = 0; j<board.getColumnCount();j++){
                if (board.getBrick(i, j).getBrickState() == BrickState.BROKEN) {
                    System.out.print("  "); // Пространство для "разбитых" кирпичей без изменения фона
                } else {
                    // Для неразбитых кирпичей используем цвета фона
                    switch (board.getBrick(i, j).getColor()) {
                        case RED:
                            System.out.print("\u001B[41m  " + "\u001B[0m"); // Красный фон
                            break;
                        case YELLOW:
                            System.out.print("\u001B[43m  " + "\u001B[0m"); // Желтый фон
                            break;
                        case BLUE:
                            System.out.print("\u001B[44m  " + "\u001B[0m"); // Синий фон
                            break;
                        // Добавьте другие цвета по аналогии при необходимости
                        default:
                            System.out.print("  "); // Если цвет не определен, выводим пространство без фона
                            break;
                    }
                }

            }
            System.out.print("| "+(i+1));
            System.out.println();
        }
        System.out.print("   ");
        for(int j = 0; j<board.getColumnCount();j++){
            System.out.print((j+1) + " ");
        }
        System.out.println();
    }

    private void input(){
        System.out.println("Enter row: ");
        int row = scanner.nextInt();
        row --;

        if(row<0 || row> board.getRowCount()-1){
            System.out.println("Incorrect  input");
            input();
            return;
        }

        System.out.println("Enter column: ");
        int column = scanner.nextInt();
        column--;

        if(column<0 || column> board.getRowCount()-1){
            System.out.println("Incorrect input");
            input();
            return;
        }
        if(board.getBrick(row,column).getBrickState() == BrickState.BROKEN){
            System.out.println("Incorrect input");
        }

        board.removeBrickGroup(row,column);
        if(board.isBoardClean()){
            board.generateBricks();
        }

    }



}

