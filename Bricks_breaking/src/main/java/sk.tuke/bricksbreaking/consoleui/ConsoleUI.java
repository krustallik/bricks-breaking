package sk.tuke.bricksbreaking.consoleui;

import org.springframework.beans.factory.annotation.Autowired;
import sk.tuke.bricksbreaking.core.Board;
import sk.tuke.bricksbreaking.core.BrickState;
import sk.tuke.bricksbreaking.core.GameState;
import sk.tuke.bricksbreaking.entity.Comment;
import sk.tuke.bricksbreaking.entity.Rating;
import sk.tuke.bricksbreaking.entity.Score;
import sk.tuke.bricksbreaking.service.CommentService;
import sk.tuke.bricksbreaking.service.CommentServiceJDBC;
import sk.tuke.bricksbreaking.service.GameStudioException;
import sk.tuke.bricksbreaking.service.RatingService;
import sk.tuke.bricksbreaking.service.RatingServiceJDBC;
import sk.tuke.bricksbreaking.service.ScoreService;
import sk.tuke.bricksbreaking.service.ScoreServiceJDBC;

import java.util.Date;
import java.util.InputMismatchException;

import java.util.List;
import java.util.Scanner;
// Main class for Console User Interface
public class ConsoleUI {


    // Board instance for the game
    private final Board board;
    // Scanner for input from the console
    private static final Scanner scanner = new Scanner(System.in);
    // Services for handling scores, comments, and ratings
    @Autowired
    private ScoreService scoreService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private RatingService ratingService;

    // Constructor initializing the board
    public ConsoleUI(Board board) {
        this.board = board;
    }

    public void play(){



        // Getting player's name and setting game name
        String playerName = getStringFromInput("Name");
        String gameName = "BricksBreaking";

        // Game loop
        print();
        do {
            input();
            print();
        } while (board.getGameState() == GameState.PLAYING);

        // When game is over
        System.out.println("You lose!"+ "\n");
        System.out.println("Your score is:" + board.getPoints() + "\n");

        // Saving the score in the database
        saveScore(playerName, gameName, scoreService);

        // End menu for additional actions
        int choice;
        while((choice = inputNumberForEndMenu()) != 0) {
            showEndMenu(choice, playerName, gameName, scoreService, commentService, ratingService);
        }
    }

    // Method for getting an integer input for end menu options
    private int inputNumberForEndMenu(){
        int choice = 0;
        System.out.print("\n---------------------------------------");
        System.out.println("Choose menu option:");
        System.out.println("0) Exit game");
        System.out.println("1) Show top 10 scores");
        System.out.println("2) Write comment");
        System.out.println("3) Show 10 last comments");
        System.out.println("4) Set rating for game");
        System.out.println("5) Show average game rating");
        System.out.println("6) Show your rating for the game");
        System.out.println("---------------------------------------");
        do {
            while (!scanner.hasNextInt()) {
                System.out.println("That's not a number!");
                scanner.next();
                System.out.println("Enter a number (0-6):");
            }
            choice = scanner.nextInt();
            if (choice < 0 || choice > 6) {
                System.out.println("Please enter a valid number between 0 and 6.");
            }
        } while (choice < 0 || choice > 6);

        return choice;
    }

    // Handling choices from the end menu
    private void showEndMenu(int choice, String playerName, String gameName, ScoreService scoreService, CommentService commentService, RatingService ratingService){
        switch (choice) {
            case 1: // Print top 10 scores
                printTop10Score(gameName, scoreService);
                break;
            case 2: // Get a comment from the player and save it
                String comment = getStringFromInput("Comment");
                Comment comment1 = new Comment(playerName, gameName, comment, new Date());
                commentService.addComment(comment1);
                System.out.println("Thank you for commenting on the game!");
                break;
            case 3: // Print last 10 comments
                printComments(gameName, commentService);
                break;
            case 4: // Get a rating from the player and save it
                int ratingValue = getInputRating();
                Rating rating = new Rating(playerName, gameName, ratingValue, new Date());
                ratingService.setRating(rating);
                System.out.println("Thank you for rating the game!");
                break;
            case 5: // Show average rating for the game
                int averageRating = ratingService.getAverageRating(gameName);
                System.out.println("Average rating for " + gameName + " is: " + averageRating);
                break;
            case 6: // Show the player's rating for the game
                int userRating = ratingService.getRating(gameName, playerName);
                if(userRating == 0) {
                    System.out.println("You have not rated " + gameName + " yet.");
                } else {
                    System.out.println("Your rating for " + gameName + " is: " + userRating);
                }
                break;
        }
    }
    // Method to get a rating input from the player
    private int getInputRating() {
        int rating = 0;
        do {
            System.out.println("Enter your rating (1-5): ");
            while (!scanner.hasNextInt()) {
                System.out.println("That's not a number!");
                scanner.next();
                System.out.println("Enter a number (1-5):");
            }
            rating = scanner.nextInt();
            if (rating < 1 || rating > 5) {
                System.out.println("Rating must be between 1 and 5.");
            }
        } while (rating < 1 || rating > 5);
        return rating;
    }


    private void printComments(String gameName, CommentService commentService){
        System.out.println("10 last comments "+gameName+":");
        List<Comment> comments = commentService.getComments(gameName);
        for (Comment comment : comments) {
            System.out.println("Player: " + comment.getPlayer() + ", Comment: " + comment.getComment() + ", Date: " + comment.getCommentedOn());
        }
    }

    private void saveScore(String playerName,String gameName,ScoreService scoreService){
        try {
            Score score = new Score(playerName, gameName, board.getPoints(), new Date()); // Vytvoríme nový objekt Score
            scoreService.addScore(score); // Uložíme skóre do databázy
            System.out.println("Score saved successfully.");
        } catch (GameStudioException e) {
            System.err.println("Failed to save score: " + e.getMessage());
        }

    }
    private void printTop10Score(String gameName,ScoreService scoreService){
        System.out.println("Top 10 Scores for "+gameName+":");
        List<Score> topScores = scoreService.getTopScores(gameName);
        for (Score topScore : topScores) {
            System.out.println("Player: " + topScore.getPlayer() + ", Score: " + topScore.getPoints() + ", Date: " + topScore.getPlayedAt());
        }
    }




    private void print() {
        printHeader();
        printBoard();
    }

    private void printHeader(){
        System.out.println("Magic wands:" + board.getMagicWand());
        System.out.println("Score:" + board.getPoints());
        System.out.println("Game board:\n");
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
            board.setMagicWand(board.getMagicWand()-1);
            if(board.getMagicWand()==0){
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

    private String getStringFromInput(String name) {
        Scanner scanner = new Scanner(System.in);
        String inputString = "";
        System.out.println("Enter your "+ name +':');
        while(inputString.isEmpty()) {
            inputString = scanner.nextLine();
            if (inputString.isEmpty()) {
                System.out.println(name+"cannot be empty. Please enter your "+name + ':');
            }
        }
        return inputString;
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

}

