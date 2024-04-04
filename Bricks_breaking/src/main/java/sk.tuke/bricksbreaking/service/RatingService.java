package sk.tuke.bricksbreaking.service;

import sk.tuke.bricksbreaking.entity.Rating;

public interface RatingService {

    /**
     * Adds or updates a rating made by a player for a game.
     * @param rating The rating object that includes player, game, rating, and rated on.
     */
    void setRating(Rating rating);

    /**
     * Gets the average rating for a specified game.
     * @param game The name of the game.
     * @return The average rating for the game as an integer.
     */
    int getAverageRating(String game);

    /**
     * Gets the rating given by a specific player for a specific game.
     * @param game The name of the game.
     * @param player The name of the player.
     * @return The rating given by the player for the game as an integer. If no rating is found, this could return a default value or indicator (e.g., -1).
     */
    int getRating(String game, String player);

    /**
     * Deletes all ratings from the storage.
     */
    void reset();
}
