package sk.tuke.gamestudio.server.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.ui.Model;
import sk.tuke.gamestudio.core.Board;
import sk.tuke.gamestudio.core.Brick;
import sk.tuke.gamestudio.core.BrickState;
import sk.tuke.gamestudio.core.GameState;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.entity.User;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.UserService;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller //Marking that this file is controller
@RequestMapping("/BricksBreaking")//adress
@Scope(WebApplicationContext.SCOPE_SESSION)
public class BricksController {

    @Autowired
    private ScoreService scoreService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private RatingService ratingService;
    @Autowired
    private UserService userService;

    private boolean gameLost = false;
    private int finalScore;



    private Board board = new Board(12,12);

    @RequestMapping
    public String BricksBreaking(@RequestParam(required = false) Integer row, @RequestParam(required = false) Integer column,Model model,HttpSession session) {
        if (lostFunction(model, session)) return gameOver(finalScore, model);

        if (row != null && column != null) {
            Brick targetBrick = board.getBrick(row, column);

            // Attempt to remove brick group if the target brick is not broken
            if (targetBrick.getBrickState() != BrickState.BROKEN) {
                boolean removed = board.removeBrickGroup(row, column);

                // If no bricks were removed, decrement a magic wand
                if (!removed && board.getMagicWand() > 0) {
                    board.setMagicWand(board.getMagicWand() - 1);
                }
            }

            // Check if game should end
            if (board.getMagicWand() <= 0) {
                board.setState(GameState.LOST);
            }

            if (lostFunction(model, session)) return gameOver(finalScore, model);
        }

        // Check if the board is clean and regenerate bricks if needed
        if (board.isBoardClean()) {
            board.generateBricks();
        }

        model.addAttribute("magicWands", board.getMagicWand());
        model.addAttribute("score", board.getPoints());

        return "BricksBreaking";
    }

    private boolean lostFunction(Model model, HttpSession session) {
        if (board.getState() == GameState.LOST) {
            gameLost = true;
            finalScore = board.getPoints(); // Assuming you have a method to get points
            String userLogin = (String) session.getAttribute("userLogin"); // Get the user login from the session
            if (userLogin != null) {
                User user = userService.findUserByLogin(userLogin); // Find the user from the login
                if (user != null) {
                    scoreService.addScore(new Score(user.getLogin(), "BricksBreaking", finalScore, new Date())); // Save the score
                }
            }
            model.addAttribute("finalScore", finalScore);
            model.addAttribute("gameLost", gameLost);
            return true;
        }
        return false;
    }


    @RequestMapping("/new")
    public String newGame(){
        this.board = new Board(12,12);
        this.gameLost = false;
        return("redirect:/BricksBreaking");
    }

    @RequestMapping("/gameOver")
    private String gameOver(Integer finalScore, Model model) {
        model.addAttribute("finalScore", finalScore);
        model.addAttribute("topScores", scoreService.getTopScores("BricksBreaking"));
        model.addAttribute("lastComments", commentService.getComments("BricksBreaking"));
        model.addAttribute("averageRating", ratingService.getAverageRating("BricksBreaking"));
        return "gameOver"; // Return the name of the gameOver template
    }





    public String getHtmlBoard() {
        StringBuilder sb = new StringBuilder();
        int columns = board.getColumnCount();
        // Each cell takes up an equal portion of the table width, which is set to 25% of the screen
        double cellWidth = 100.0 / columns;  // Calculate the width of one cell in percentage terms

        // Add styles to ensure the table layout is as expected
        sb.append("<style>\n");
        sb.append("table { width: 25%; margin: auto; border-collapse: collapse; }\n"); // Table takes up 25% of screen width
        sb.append("td { width: " + cellWidth + "%; padding: 0; }\n"); // Cell width is dynamic and based on the number of columns
        sb.append("img { width: 100%; height: auto; }\n"); // Image fills the cell, maintaining aspect ratio
        sb.append("</style>\n");


        sb.append("<table style='border: 3px solid black;'>\n"); // Start of table

        for (int row = 0; row < board.getRowCount(); row++) {
            sb.append("<tr>\n"); // Start of row
            for (int col = 0; col < columns; col++) {
                sb.append("<td>\n");

                sb.append("<a href='/BricksBreaking?row=" + row + "&column=" + col + "'>\n");

                sb.append(getStyleForBrick(row, col)); // Add style or image based on brick state and color
                sb.append("</a>\n");

                sb.append("</td>\n"); // End of cell
            }
            sb.append("</tr>\n"); // End of row
        }

        sb.append("</table>\n"); // End of table
        return sb.toString();
    }

    private String getStyleForBrick(int row, int col) {
        if (board.getBrick(row, col).getBrickState() == BrickState.BROKEN) {
            return "<div style='width:100%; height:auto; background-color:var(--body-bg-color);'></div>";  // Apply background color
        } else {
            // Choose background image based on brick color
            switch (board.getBrick(row, col).getColor()) {
                case RED:
                    return "<img src='/images/BricksBreaking/red_square.png' style='width:100%;height:auto;'>";
                case YELLOW:
                    return "<img src='/images/BricksBreaking/yellow_square.png' style='width:100%;height:auto;'>";
                case BLUE:
                    return "<img src='/images/BricksBreaking/blue_square.png' style='width:100%;height:auto;'>";
                default:
                    return "<div style='width:100%; height:auto; background-color:var(--body-bg-color);'></div>";
            }
        }
    }



}