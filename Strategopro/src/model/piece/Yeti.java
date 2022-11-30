package model.piece;

/**
 * The class Yeti represents a Movable Piece, member of the blue Army.
 */

public class Yeti extends Beast{

    private static final String color="blue";

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Yeti with power 5.
     */

    public Yeti() {
        super(color);
    }
}
