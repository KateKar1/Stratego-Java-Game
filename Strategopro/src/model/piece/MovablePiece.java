package model.piece;

/**
 * The class MovablePiece represents all the Pieces that can be moved in the game.
 */

public abstract class MovablePiece extends Piece{

    /**
     * Power represents the power of each piece.
     */

    protected int power;

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new MovablePiece with 'power' power.
     * @param power
     */

    MovablePiece(int power){
        this.power=power;
    }

    /**
     *<b>accessor</b>:Returns the power of each piece <br />
     *<p><b>Postcondition:</b> returns the power </p>
     * @return power
     */

    public int getPower() {
        return power;
    }

}
