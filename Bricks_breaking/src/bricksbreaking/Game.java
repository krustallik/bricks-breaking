package bricksbreaking;

import bricksbreaking.core.Board;
import bricksbreaking.consoleui.ConsoleUI;

public class Game {
    public static void main(String[] args) {


        ConsoleUI.printRules();
        Board board = new Board(ConsoleUI.askForRowsCount(), ConsoleUI.askForColumnsCount());
        ConsoleUI ui = new ConsoleUI(board);
        ui.play();
    }
}
