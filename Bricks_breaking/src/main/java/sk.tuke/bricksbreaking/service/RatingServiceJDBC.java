package sk.tuke.bricksbreaking.service;

import sk.tuke.bricksbreaking.entity.Rating;

import java.sql.*;

public class RatingServiceJDBC implements RatingService {
    private static final String JDBC_URL = "jdbc:postgresql://localhost/gamestudio";
    private static final String JDBC_USER = "postgres";
    private static final String JDBC_PASSWORD = "wowa1365";
    private static final String INSERT_OR_UPDATE_RATING =
            "INSERT INTO rating (player, game, rating, ratedOn) VALUES (?, ?, ?, ?) " +
                    "ON CONFLICT (player, game) DO UPDATE SET rating = EXCLUDED.rating, ratedOn = EXCLUDED.ratedOn";
    private static final String SELECT_AVERAGE_RATING =
            "SELECT AVG(rating) FROM rating WHERE game = ?";
    private static final String SELECT_RATING =
            "SELECT rating FROM rating WHERE game = ? AND player = ?";
    private static final String DELETE_RATINGS =
            "DELETE FROM rating";

    @Override
    public void setRating(Rating rating) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(INSERT_OR_UPDATE_RATING)) {
            statement.setString(1, rating.getPlayer());
            statement.setString(2, rating.getGame());
            statement.setInt(3, rating.getRating());
            statement.setTimestamp(4, new Timestamp(rating.getRatedOn().getTime()));
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getAverageRating(String game) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT_AVERAGE_RATING)) {
            statement.setString(1, game);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    @Override
    public int getRating(String game, String player) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             PreparedStatement statement = connection.prepareStatement(SELECT_RATING)) {
            statement.setString(1, game);
            statement.setString(2, player);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                return rs.getInt("rating");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0; // alebo iná logika pre prípad, že neexistuje hodnotenie
    }

    @Override
    public void reset() {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(DELETE_RATINGS);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
