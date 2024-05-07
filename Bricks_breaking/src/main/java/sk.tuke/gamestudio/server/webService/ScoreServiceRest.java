package sk.tuke.gamestudio.server.webService;

import org.springframework.web.bind.annotation.*;
import sk.tuke.gamestudio.entity.Score;
import sk.tuke.gamestudio.service.ScoreService;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/score")
public class ScoreServiceRest {
    private final ScoreService scoreService;

    public ScoreServiceRest(ScoreService scoreService) {
        this.scoreService = scoreService;
    }
    @GetMapping("/{game}")
    public List<Score> getTopScores(@PathVariable @Valid String game) {
        return scoreService.getTopScores(game);
    }

    //POST -> http://localhost:8080/api/score
    @PostMapping
    public void addScore(@RequestBody Score score) {
        scoreService.addScore(score);
    }
}



