package model.piece;

/**
 * This class represents all the pieces that have special powers in the game.
 */

public abstract class SpecialMovablePiece extends MovablePiece {

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new piece with special powers.
     * @param power (power of each piece)
     */

    SpecialMovablePiece(int power){
        super(power);
    }

    /**
     *<b>transformer</b>:The special abilities of each piece <br />
     */

    public void SpecialPower(){}

}
