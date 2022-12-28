package model.capturedpieces;

import model.piece.MovablePiece;
import model.piece.Piece;

import java.util.ArrayList;

/**
 * A class which stores all the defeated pieces of a player and some other methods.
 */

public class CapturedPieces {

    /**
     * An array list which stores all the captured pieces.
     */

    private ArrayList<Piece> CapturedPieces;

    public CapturedPieces(){
        CapturedPieces=new ArrayList<>();
    }

    /**
     * <b>accessor</b>:Returns the defeated pieces <br />
     * <p><b>Postcondition:</b> The defeated pieces have been returned </p>
     * @param x coordinate
     * @param y coordinate
     * @return a piece that has been previously defeated.
     */

    public void ReturnPiece (int x, int y){
    }

    /**
     * <b>transformer</b>:Adds pieces to Captured Pieces <br />
     * <p><b>Postcondition:</b> The pieces have been added </p>
     * @param piece
     */

    public void KillPiece (MovablePiece piece){
        CapturedPieces.add(piece);
    }

    public ArrayList<Piece> getCapturedPieces() {
        return CapturedPieces;
    }
}
