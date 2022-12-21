package model.piece;

/**
 * The class MovablePiece represents all the Pieces that can be moved in the game.
 */

public class MovablePiece extends Piece{

    /**
     * Power represents the power of each piece.
     */

    protected int power;

    /**
     * HasBeenRevived is true if a piece has been revived or false otherwise.
     */

    private boolean HasBeenRevived;

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new MovablePiece with 'power' power and an array Possible Moves.
     * @param power
     */

    public MovablePiece(int power){
        this.power=power;
    }

    /**
     *<b>accessor</b>:Returns the power of each piece <br />
     *<b>Postcondition:</b> returns the power.
     * @return power
     */

    public int getPower() {
        return power;
    }


    /**
     * <b>observer</b>:Returns if the piece that attacks the opponent has won. <br />
     * <b>Postcondition:</b> returns if the piece has won.
     * @param op ( opponent )
     * @return true if the piece that makes the attack has higher power and false otherwise.
     */

    public boolean GreaterPow (Piece op){
        return true;
    }

    /**
     * <b>observer</b>:Returns true if a piece has been revived, also it changes the value of hasbeenrevived
     * to true. <br />
     * <b>Postcondition:</b> returns true if a piece has been revived, false otherwise.
     * @return true
     */

    public boolean HasBeenRevived (){
        return true;
    }



}
