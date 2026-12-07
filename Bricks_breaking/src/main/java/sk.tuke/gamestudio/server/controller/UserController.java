package sk.tuke.gamestudio.server.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.WebApplicationContext;
import sk.tuke.gamestudio.entity.Comment;
import sk.tuke.gamestudio.entity.Rating;
import sk.tuke.gamestudio.entity.User;
import sk.tuke.gamestudio.service.CommentService;
import sk.tuke.gamestudio.service.RatingService;
import sk.tuke.gamestudio.service.ScoreService;
import sk.tuke.gamestudio.service.UserService;

import javax.servlet.http.HttpSession;
import java.util.Date;

@Controller
@RequestMapping("/")
@Scope(WebApplicationContext.SCOPE_SESSION)
public class UserController {
    @Autowired
    private ScoreService scoreService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private RatingService ratingService;
    @Autowired
    private UserService userService;

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String login(@RequestParam String login, @RequestParam String password, HttpSession session) {

        User user = userService.findUserByLogin(login);
        if(login.trim().isEmpty()||password.trim().isEmpty()){
            return "redirect:/";
        }
        else if (user == null) {
            user = new User(login, password);
            userService.createUser(user);
        } else if (!user.getPassword().equals(password)) {
            user = null;
            return "redirect:/";  // Redirect back to login on password mismatch
        }
        session.setAttribute("userLogin", login);
        // Set user as logged in
        return "/BricksBreaking";  // Redirect to game on success
    }

    @RequestMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();  // This will remove the session data, effectively logging out the user
        return "redirect:/";  // Redirect to login page or wherever you see fit
    }

    @RequestMapping("/addComment")
    public String addComment(@RequestParam String commentText, @RequestParam String game, HttpSession session) {
        String login = (String) session.getAttribute("userLogin");
        if (login == null) {
            return "redirect:"; // Redirect to login page if login not found in session
        }
        User user = userService.findUserByLogin(login);
        if (user == null) {
            return "redirect:"; // Redirect to home if user not found
        }
        Comment comment = new Comment(user.getLogin(), game, commentText, new Date());
        commentService.addComment(comment);
        return "redirect:/BricksBreaking/gameOver";
    }

    // Adding a rating
    @RequestMapping(value = "/addRating", method = RequestMethod.POST)
    public String addRating(@RequestParam int rating, @RequestParam String game, HttpSession session) {

        String login = (String) session.getAttribute("userLogin");
        if (login == null) {
            return "redirect:"; // Redirect to login page if login not found in session
        }
        User user = userService.findUserByLogin(login);
        if (user == null) {
            return "redirect:/"; // Redirect to home if user not found
        }
        Rating newRating = new Rating(login, game, rating, new Date());
        ratingService.setRating(newRating);
        return "redirect:/BricksBreaking/gameOver";  // Correct redirect path
    }
}
