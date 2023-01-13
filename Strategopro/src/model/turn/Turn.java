package model.turn;

import model.player.Player;

/**
 * This class represents what happens in each player's turn.
 */

public class Turn {

    /**
     * The variable PlayerID stores the ID of the player which is currently his turn.
     */

    private Player PlayerID;

    /**
     * Constructor
     * <b>Postcondition:</b> A new turn is created.
     */

    public Turn(Player player){
        PlayerID = player;
    }

    /**
     *<b>transformer</b>: Sets the PlayerID of the4 player which is playing <br />
     * <p><b>Postcondition:</b> The turn has been changed</p>
     */

    public void changeTurn(){
        this.PlayerID=PlayerID.getOpponent();
    }

    /**
     *<b>accessor</b>: Returns the PlayerID <br />
     * <p><b>Postcondition:</b> The player's turn which is playing has been returned</p>
     * @return PlayerID
     */

    public Player getTurn(){
        return PlayerID;
    }

}
