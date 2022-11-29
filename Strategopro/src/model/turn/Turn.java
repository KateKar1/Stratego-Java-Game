package model.turn;

/**
 * This class represents what happens in each player's turn.
 */

public class Turn {

    /**
     * The variable PlayerID stores the ID of the player which is currently his turn.
     */

    private int PlayerID;

    /**
     * Constructor
     * <b>Postcondition:</b> A new turn is created.
     */

    public Turn(){
        PlayerID=1;

    }

    /**
     *
     * @return
     */

    public boolean MovePiece(){
        return true;
    }

    public boolean AttackOp(){
        return true;
    }

    public boolean Successful_Turn(){
        return true;
    }




}
