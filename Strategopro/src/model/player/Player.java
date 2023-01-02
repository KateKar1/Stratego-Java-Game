package model.player;

import model.army.Army;
import model.capturedpieces.CapturedPieces;

import java.util.ArrayList;

/**
 * This class creates a new player
 */

public class Player {

    private Player opponent;

    /**
     * The player's name.
     */
    private String name;
    /**
     * The player's army.
     */
    private Army army;
    /**
     * The player's captured pieces.
     */
    private CapturedPieces mycapturedpieces;
    /**
     * The number of attacks.
     */
    private int numofattacks;
    /**
     * The number of successful attacks.
     */
    private int successattacks;
    /**
     * The number of rescues made by the player.
     */
    private int numofrescues;
    /**
     * Indicates if the player has played or not.
     */
    private boolean hasplayed;
    /**
     * The total number of captures.
     */
    private int numofcaptures;


    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Player with 'name' name and 'army' army.
     * Also, the value of the variable hasplayed is set to false and mycapturedpieces has been
     * initialized.
     * @param name ( player's name )
     *
     */

    public Player(String name){
        this.name=name;
        army = new Army(name);
        hasplayed=false;
        mycapturedpieces = new CapturedPieces();
        numofattacks=0;
        successattacks=0;
        numofrescues=0;
        numofcaptures=0;
    }

    /**
     * <b>observer</b>: Returns if a player has played or not  <br />
     * <p><b>Postcondition:</b> the value of has played has been returned </p>
     * @return the value of has played
     */

    public boolean hasPlayed(){
        return this.hasplayed;
    }

    /**
     * <b>transformer</b>: Changes the value of has played to true  <br />
     * <p><b>Postcondition:</b> the value of has played has been changed to true </p>
     */

    public void Played(){
        this.hasplayed=true;
    }

    public void HasNotPlayed(){
        this.hasplayed=false;
    }

    /**
     * <b>transformer</b>: sets the player's name to newname.
     * <p><b>Postcondition:</b>  sets the player's name</p>
     * @param newName
     */

    public void setName(String newName){
        this.name=newName;
    }

    /**
     * <b>accessor</b>:Returns the name of the player <br />
     * <p><b>Postcondition:</b> returns the name of the player </p>
     * @return name
     */

    public String getName(){
        return name;
    }

    /**
     * <b>transformer</b>: sets the army to new army
     * <p><b>Postcondition:</b> the army has been set to new army</p>
     * @param newArmy
     */

    public void setArmy(Army newArmy){
        this.army=newArmy;
    }

    /**
     * <b>accessor</b>: Return the army <br />
     * <p><b>Postcondition:</b> the army has been returned </p>
     * @return the army
     */

    public Army getArmy(){
        return army;
    }

    /**
     * <b>observer</b>: Returns true if the player can make a move <br />
     * @return true if the player can make a move false otherwise.
     */

    public boolean isMovable(){
        return true;
    }

    /**
     * <b>observer</b>: Indicates if the player has lost all his pieces <br />
     * <p><b>Postcondition:</b> the player has lost/p>
     * @return true if the player has lost, false otherwise.
     */

    public boolean HasLost(){
        return true;
    }

    /**
     * <b>accessor</b>: Return the captured pieces <br />
     * <p><b>Postcondition:</b> the captured pieces have been returned</p>
     * @return mycapturedpieces
     */

    public CapturedPieces getMycapturedpieces(){
        return mycapturedpieces;
    }

    /**
     * <b>accessor</b>: Return the attack success rate <br />
     * <p><b>Postcondition:</b> the attack success rate has been returned</p>
     * @return the attack success rate.
     */

    public int GetAttackSuccessRate(){
        return successattacks/numofattacks;
    }

    /**
     * <b>accessor</b>: Return the number of rescues <br />
     * <p><b>Postcondition:</b> the number of rescues has been returned</p>
     * @return the number of rescues.
     */

    public int GetRescues(){
        return numofrescues;
    }

    /**
     * <b>accessor</b>: Return the number of captures <br />
     * <p><b>Postcondition:</b> the number of captures has been returned</p>
     * @return the number of captures.
     */

    public int GetCaptures(){
        return numofcaptures;
    }

    /**
     * <b>transformer</b>: Increase the number of attacks <br />
     * <p><b>Postcondition:</b> numofattacks has been increased</p>
     */

    public void IncreaseNumOfAttacks(){
        numofattacks++;
    }

    public int getNumofattacks(){
        return numofattacks;
    }

    /**
     * <b>transformer</b>: Increase the number of successful attacks <br />
     * <p><b>Postcondition:</b> successattacks has been increased</p>
     */

    public void IncreaseNumOfSuccessfulAtt(){
        successattacks++;
    }

    public int getSuccessattacks(){
        return successattacks;
    }

    /**
     * <b>transformer</b>: Increase the number of captures <br />
     * <p><b>Postcondition:</b> numofcaptures has been increased</p>
     */

    public void IncreaseNumOfCaptures(){
        numofcaptures++;
    }

    /**
     * <b>transformer</b>: Increase the number of rescues <br />
     * <p><b>Postcondition:</b> numofrescues has been increased</p>
     */

    public void IncreaseNumOfRescues(){
        numofrescues++;
    }

    public void setOpponent(Player op){
        opponent=op;
    }

    public Player getOpponent() {
        return opponent;
    }

}
