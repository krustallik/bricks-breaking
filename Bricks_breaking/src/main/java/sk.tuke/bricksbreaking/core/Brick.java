package sk.tuke.bricksbreaking.core;


public class Brick {
    private BrickState state = BrickState.INTACT;
    private BrickColor color;
    public Brick(){
        this.state=BrickState.INTACT;
    }

    public BrickState getBrickState(){
        return state;
    }
    protected void setStateBroken(){
        this.state = BrickState.BROKEN;
    }
    public BrickColor getColor(){
        return color;
    }

    public Brick(BrickColor color){
        this.color = color;
    }

    public void setColor(BrickColor color) {
        this.color = color;
    }

    public void setBrickState(BrickState brickState) {
        this.state = brickState;
    }
}
