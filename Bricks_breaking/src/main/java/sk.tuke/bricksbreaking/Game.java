package sk.tuke.bricksbreaking;

import sk.tuke.bricksbreaking.core.Board;
import sk.tuke.bricksbreaking.consoleui.ConsoleUI;
import sk.tuke.bricksbreaking.entity.Score;
import sk.tuke.bricksbreaking.service.ScoreService;
import sk.tuke.bricksbreaking.service.ScoreServiceJDBC;

public class Game {
    public static void main(String[] args) {
        ConsoleUI.printRules();
        Board board = new Board(ConsoleUI.askForRowsCount(), ConsoleUI.askForColumnsCount());
        ConsoleUI ui = new ConsoleUI(board);
        ui.play();
    }
}
