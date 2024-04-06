package sk.tuke.bricksbreaking;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import sk.tuke.bricksbreaking.consoleui.ConsoleUI;
import sk.tuke.bricksbreaking.core.Board;
import sk.tuke.bricksbreaking.service.CommentService;
import sk.tuke.bricksbreaking.service.CommentServiceJPA;
import sk.tuke.bricksbreaking.service.RatingService;
import sk.tuke.bricksbreaking.service.RatingServiceJPA;
import sk.tuke.bricksbreaking.service.ScoreService;
import sk.tuke.bricksbreaking.service.ScoreServiceJPA;


@SpringBootApplication //main trieda
@Configuration //oznacenie ze tu su komponenty
public class SpringClient {
    public static void main(String[] args) {
        SpringApplication.run(SpringClient.class);
    }
    @Bean
    public CommandLineRunner runner(ConsoleUI consoleUI) {
        return s -> consoleUI.play();
    }


    @Bean
    public Board board() {
        return new Board(ConsoleUI.askForRowsCount(),ConsoleUI.askForColumnsCount());
    }

    @Bean
     ConsoleUI consoleUI(){
        return new ConsoleUI(board());
    }

    @Bean
    public ScoreService scoreService(){
        return new ScoreServiceJPA();
    }
    @Bean
    public CommentService commentService(){
        return new CommentServiceJPA();
    }
    @Bean
    public RatingService ratingService(){
        return new RatingServiceJPA();
    }
}

