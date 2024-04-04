package test.service;

import sk.tuke.bricksbreaking.entity.Rating;
import sk.tuke.bricksbreaking.service.RatingService;
import sk.tuke.bricksbreaking.service.RatingServiceJDBC;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RatingServiceTest {
    private RatingService ratingService = new RatingServiceJDBC();

    @BeforeEach
    public void setUp() {
        // Pred každým testom resetujeme databázu, aby sme mali čisté prostredie.
        ratingService.reset();
    }

    @Test
    public void testSetAndGetRating() {
        String game = "mines";
        String player = "Jaro";
        int ratingValue = 4;
        Rating rating = new Rating(player, game, ratingValue, new Date());

        ratingService.setRating(rating);

        assertEquals(ratingValue, ratingService.getRating(game, player));
    }

    @Test
    public void testUpdateRating() {
        String game = "mines";
        String player = "Jaro";
        Rating initialRating = new Rating(player, game, 3, new Date());
        Rating updatedRating = new Rating(player, game, 5, new Date());

        ratingService.setRating(initialRating);
        ratingService.setRating(updatedRating);

        assertEquals(5, ratingService.getRating(game, player));
    }

    @Test
    public void testGetAverageRating() {
        ratingService.setRating(new Rating("Jaro", "mines", 5, new Date()));
        ratingService.setRating(new Rating("Katka", "mines", 3, new Date()));
        ratingService.setRating(new Rating("Peter", "mines", 4, new Date()));

        // Pozor, priemer môže byť zaokrúhlený, závisí od implementácie getAverageRating
        assertEquals(4, ratingService.getAverageRating("mines"));
    }

    @Test
    public void testReset() {
        ratingService.setRating(new Rating("Jaro", "mines", 5, new Date()));
        ratingService.reset();

        assertEquals(0, ratingService.getAverageRating("mines"));
    }
}
