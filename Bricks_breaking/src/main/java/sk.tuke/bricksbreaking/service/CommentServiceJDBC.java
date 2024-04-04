package sk.tuke.bricksbreaking.service;

import sk.tuke.bricksbreaking.entity.Comment;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class CommentServiceJDBC implements CommentService {
    private static final String JDBC_URL = "jdbc:postgresql://localhost/gamestudio";
    private static final String JDBC_USER = "postgres";
    private static final String JDBC_PASSWORD = "wowa1365";
    private static final String INSERT_STATEMENT = "INSERT INTO coment (player, game, coment, commentedOn) VALUES (?, ?, ?, ?)";
    private static final String SELECT_STATEMENT = "SELECT player, game, coment, commentedOn FROM coment WHERE game = ? ORDER BY commentedOn DESC LIMIT 10";
    private static final String DELETE_STATEMENT = "DELETE FROM coment";

    @Override
    public void addComment(Comment comment) {
        try (var connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             var preparedStatement = connection.prepareStatement(INSERT_STATEMENT)) {
            preparedStatement.setString(1, comment.getPlayer());
            preparedStatement.setString(2, comment.getGame());
            preparedStatement.setString(3, comment.getComment());
            preparedStatement.setTimestamp(4, new Timestamp(comment.getCommentedOn().getTime()));
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new GameStudioException(e);
        }
    }

    @Override
    public List<Comment> getComments(String game) {
        List<Comment> comments = new ArrayList<>();
        try (var connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             var preparedStatement = connection.prepareStatement(SELECT_STATEMENT)) {
            preparedStatement.setString(1, game);
            try (var resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    Comment comment = new Comment(
                            resultSet.getString("player"),
                            resultSet.getString("game"),
                            resultSet.getString("coment"),
                            resultSet.getTimestamp("commentedOn"));
                    comments.add(comment);
                }
            }
        } catch (SQLException e) {
            throw new GameStudioException(e);
        }
        return comments;
    }

    @Override
    public void reset() {
        try (var connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             var statement = connection.createStatement()) {
            statement.executeUpdate(DELETE_STATEMENT);
        } catch (SQLException e) {
            throw new GameStudioException(e);
        }
    }
}
