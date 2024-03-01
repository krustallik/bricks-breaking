package bricksbreaking.core;


public class Brick {
    private BrickState state = BrickState.INTACT;
    private BricksColor color;
    public Brick(BrickState state){
        this.state=state;
    }

    public BrickState getBrickState(){
        return state;
    }
    public void setState(BrickState state){
        this.state = state;
    }
    public BricksColor getColor(){
        return color;
    }

    public Brick(BricksColor color){
        this.color = color;
    }
}
