package sk.tuke.bricksbreaking.service;

import sk.tuke.bricksbreaking.entity.Comment;

import java.util.List;

public interface CommentService {

    /**
     * adds a new comment to storage
     * @param comment comment object to be added
     */
    void addComment(Comment comment);

    /**
     * Get 10 highest comments from the storage for the game named <code>game</code>
     * @param game name of the game
     * @return list of the (at most) 10 comments
     */
    List<Comment> getComments(String game);

    /**
     * deletes all comments in the storage (for all games)
     */
    void reset();
}
