package board;

/**
 * This class creates the Board.
 */

import model.piece.Piece;
import model.player.Army;

public class Board {

    /**
     * Constructor
     * <b>Postcondition</b> A Board Object has been created with Red and Blue Army  .
     */

    public Board(Army R,Army B){
        R=new Army("Red");
        B=new Army("Blue");
        InBoard(R,B);
    }

    /**
     * <b>observer</b>:Observes if an array on the board is forbitten or not <br />
     * <b>Postcondition</b> it returns true if the area is forbitten and false if it's not .
     * @return true
     */

    public boolean ForbittenAreas(){
        return true;
    }

    /**
     * <b>transformer</b>: It puts the Blue and the Red Army on the correct positions <br />
     * <b>Postcondition</b> The Blue and the Red Army has been put on the correct positions.
     */
    public void InBoard(Army R,Army B){}







}
