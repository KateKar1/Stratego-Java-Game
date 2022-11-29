package model.piece;

/**
 * The class Slayer represents a Special Movable Piece.
 */

public class Slayer extends SpecialMovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Slayer with power 1.
     */

    public Slayer() {
        super(1);
    }

    /**
     * <b>transformer</b>:Kills the Dragon if he attacks first<br />
     * <b>Precondition</b>The Dragon is not killed.
     * <b>Postcondition</b>The Dragon has been killed.
     */

    @Override
    public void SpecialPower() {

    }
}
