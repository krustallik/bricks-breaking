package bricksbreaking;

import bricksbreaking.core.Board;
import bricksbreaking.consoleui.ConsoleUI;

public class Game {
    public static void main(String[] args) {



        Board board = new Board(13, 13);
        ConsoleUI ui = new ConsoleUI(board);
        ui.play();
    }
}
