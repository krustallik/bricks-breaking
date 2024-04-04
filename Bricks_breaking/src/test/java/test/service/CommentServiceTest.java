package test.service;

import sk.tuke.bricksbreaking.entity.Comment;
import sk.tuke.bricksbreaking.service.CommentService;
import sk.tuke.bricksbreaking.service.CommentServiceJDBC;
import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CommentServiceTest {
    private final CommentService commentService = new CommentServiceJDBC();

    @Test
    public void reset() {
        commentService.reset();
        assertEquals(0, commentService.getComments("BricksBreaking").size());
    }

    @Test
    public void addComment() {
        commentService.reset();
        var date = new Date();

        commentService.addComment(new Comment("Jaro", "BricksBreaking", "Great game!", date));

        var comments = commentService.getComments("BricksBreaking");
        assertEquals(1, comments.size());
        assertEquals("BricksBreaking", comments.get(0).getGame());
        assertEquals("Jaro", comments.get(0).getPlayer());
        assertEquals("Great game!", comments.get(0).getComment());
        assertEquals(date, comments.get(0).getCommentedOn());
    }

    @Test
    public void getComments() {
        commentService.reset();
        var date = new Date();
        commentService.addComment(new Comment("Jaro", "BricksBreaking", "Loved it!", date));
        commentService.addComment(new Comment("Katka", "BricksBreaking", "So fun!", date));
        commentService.addComment(new Comment("Zuzka", "tiles", "Best game ever!", date));
        commentService.addComment(new Comment("Jaro", "BricksBreaking", "Could be better.", date));

        var comments = commentService.getComments("BricksBreaking");

        assertEquals(3, comments.size());

        // Note: Assuming the comments are ordered by commentedOn DESC,
        // but your implementation might order them differently.
        assertEquals("BricksBreaking", comments.get(0).getGame());
        assertEquals("Jaro", comments.get(0).getPlayer());
        assertEquals("Could be better.", comments.get(0).getComment());
        assertEquals(date, comments.get(0).getCommentedOn());
        // The rest of the assertions would follow the similar pattern,
        // checking for other comments in the list based on your ordering.
    }
}
