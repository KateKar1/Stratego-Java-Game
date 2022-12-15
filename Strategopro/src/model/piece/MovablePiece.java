package model.piece;

/**
 * The class MovablePiece represents all the Pieces that can be moved in the game.
 */

public abstract class MovablePiece extends Piece{

    /**
     * Power represents the power of each piece.
     */

    protected int power;
    protected int PosMoves[][];

    /**
     * HasBeenRevived is true if a piece has been revived or false otherwise.
     */

    private boolean HasBeenRevived;

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new MovablePiece with 'power' power and an array Possible Moves.
     * @param power
     */

    MovablePiece(int power){
        this.power=power;
        PosMoves=new int[2][4];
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
     * <b>accessor</b>:Returns the possible moves of each piece <br />
     * <b>Postcondition:</b> returns the possible moves.
     * @param x coordinate
     * @param y coordinate
     * @return an array with the coordinates x and y of the possible moves.
     */

    public int[][] PossibleMoves(int x,int y) {
        return PosMoves;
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
