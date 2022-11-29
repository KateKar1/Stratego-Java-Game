package model;

/**
 * This class creates the Board.
 */

import model.piece.Piece;

public class Board {

    private Piece[][] GameBoard;

    /**
     * Constructor
     * <b>Postcondition</b> A Board has been created.
     */
    public Board(){
        GameBoard = new Piece [8][10];
    }

    /**
     * <b>observer</b>:Observes if an array on the board is forbitten or not <br />
     * <b>Postcondition</b> it returns true if the area is forbitten and false if it's not .
     * @return true
     */

    public boolean ForbittenAreas(){
        return true;
    }

}
