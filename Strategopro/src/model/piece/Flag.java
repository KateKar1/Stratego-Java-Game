package model.piece;

/**
 * The class Flag represents an Unmovable Piece.
 */

public class Flag extends UnmovablePiece {

    /**
     * The variable claimed is true when the flag is claimed by the opponent and false when it's not.
     */
    private boolean claimed;

    /**
     * Constructor
     *  <b>Postcondition</b>Creates a new Flag.
     */

    public Flag(){
        claimed=false;

    }


}
