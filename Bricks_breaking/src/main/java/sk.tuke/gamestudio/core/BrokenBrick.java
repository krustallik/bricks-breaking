package sk.tuke.gamestudio.core;

public class BrokenBrick extends Brick {
    public BrokenBrick() {
        super(BrickColor.NONE); // Assuming there's a NONE color or similar. Adjust as necessary.
        setStateBroken(); // Set state to BROKEN in the constructor.
    }
}
