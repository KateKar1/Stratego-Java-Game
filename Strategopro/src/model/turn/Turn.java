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

    private int numofturns=1;

    /**
     * Constructor
     * <b>Postcondition:</b> A new turn is created.
     */

    public Turn(Player player){
        PlayerID = player;
    }
    public void changeTurn(){
        this.PlayerID=PlayerID.getOpponent();
    }

    public Player getTurn(){
        return PlayerID;
    }

    /**
     * <b>observer</b>:It observes if a player has moved a piece <br />
     * @return true if he has moved a piece and false if he has not.
     */

    private boolean MovePiece(){
        return true;
    }

    /**
     * <b>observer</b>:It observes if a player has made an attack <br />
     * @return true if he has attacked the opponent and false if he has not.
     */

    private boolean AttackOp(){
        return true;
    }

    /**
     * <b>observer</b>:It observes if a player has attacked or moved <br />
     * @return true
     */

    public boolean MoveOrAttack(){
        return true;
    }

    public int IncreaseNumofturns() {
        return numofturns++;
    }
}
