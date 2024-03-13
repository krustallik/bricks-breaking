package bricksbreaking.core;

public class Player {

    public Player(int lives){
        this.lives = lives;
    }
    private  int lives;

    public  int getLives() {
        return lives;
    }

    public  void setLives(int lives) {
        this.lives = lives;
    }
}
