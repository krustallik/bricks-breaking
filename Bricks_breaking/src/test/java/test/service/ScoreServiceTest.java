package test.service;

import sk.tuke.bricksbreaking.entity.Score;
import sk.tuke.bricksbreaking.service.ScoreService;
import sk.tuke.bricksbreaking.service.ScoreServiceJDBC;
import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScoreServiceTest {
    private final ScoreService scoreService = new ScoreServiceJDBC();

    @Test
    public void reset() {
        scoreService.reset();

        assertEquals(0, scoreService.getTopScores("BricksBreaking").size());
    }

    @Test
    public void addScore() {
        scoreService.reset();
        var date = new Date();

        scoreService.addScore(new Score("Jaro", "BricksBreaking", 100, date));

        var scores = scoreService.getTopScores("BricksBreaking");
        assertEquals(1, scores.size());
        assertEquals("BricksBreaking", scores.get(0).getGame());
        assertEquals("Jaro", scores.get(0).getPlayer());
        assertEquals(100, scores.get(0).getPoints());
        assertEquals(date, scores.get(0).getPlayedAt());
    }

    @Test
    public void getTopScores() {
        scoreService.reset();
        var date = new Date();
        scoreService.addScore(new Score("Jaro", "BricksBreaking", 120, date));
        scoreService.addScore(new Score("Katka", "BricksBreaking", 150, date));
        scoreService.addScore(new Score("Zuzka", "tiles", 180, date));
        scoreService.addScore(new Score("Jaro", "BricksBreaking", 100, date));

        var scores = scoreService.getTopScores("BricksBreaking");

        assertEquals(3, scores.size());

        assertEquals("BricksBreaking", scores.get(0).getGame());
        assertEquals("Katka", scores.get(0).getPlayer());
        assertEquals(150, scores.get(0).getPoints());
        assertEquals(date, scores.get(0).getPlayedAt());

        assertEquals("BricksBreaking", scores.get(1).getGame());
        assertEquals("Jaro", scores.get(1).getPlayer());
        assertEquals(120, scores.get(1).getPoints());
        assertEquals(date, scores.get(1).getPlayedAt());

        assertEquals("BricksBreaking", scores.get(2).getGame());
        assertEquals("Jaro", scores.get(2).getPlayer());
        assertEquals(100, scores.get(2).getPoints());
        assertEquals(date, scores.get(2).getPlayedAt());
    }
}

