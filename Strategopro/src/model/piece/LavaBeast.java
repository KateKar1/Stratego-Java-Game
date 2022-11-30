package model.piece;

/**
 * The class LavaBeast represents a Movable Piece, member of the red Army.
 */

public class LavaBeast extends Beast {

    private static final String color="red";

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new LavaBeast with power 5.
     */

    public LavaBeast() {
        super(color);
    }
}
