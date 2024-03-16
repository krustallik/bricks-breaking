package bricksbreaking;

import bricksbreaking.core.Board;
import bricksbreaking.consoleui.ConsoleUI;
import bricksbreaking.entity.Score;
import bricksbreaking.service.ScoreService;
import bricksbreaking.service.ScoreServiceJDBC;

public class Game {
    public static void main(String[] args) {
        ConsoleUI.printRules();
        Board board = new Board(ConsoleUI.askForRowsCount(), ConsoleUI.askForColumnsCount());
        ConsoleUI ui = new ConsoleUI(board);
        ui.play();
    }
}
