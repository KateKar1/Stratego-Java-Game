package model.player;

import model.army.Army;
import model.capturedpieces.CapturedPieces;

/**
 * This class creates a new player
 */

public class Player {

    /**
     * The player's opponent.
     */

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
     * Is true if the player has captured the flag and false if he has not.
     */
    private boolean hasCapturedFlag;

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
        hasCapturedFlag = false;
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

    /**
     * <b>transformer</b>: Changes the value of has played to false  <br />
     * <p><b>Postcondition:</b> the value of has played has been changed to false </p>
     */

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
     * <b>accessor</b>: Return the captured pieces <br />
     * <p><b>Postcondition:</b> the captured pieces have been returned</p>
     * @return mycapturedpieces
     */

    public CapturedPieces getMycapturedpieces(){
        return mycapturedpieces;
    }

    /**
     * <b>transformer</b>: Increase the number of attacks <br />
     * <p><b>Postcondition:</b> numofattacks has been increased</p>
     */

    public void IncreaseNumOfAttacks(){
        numofattacks++;
    }

    /**
     * <b>accessor</b>: Get the number of attacks <br />
     * <p><b>Postcondition:</b> numofattacks has been returned</p>
     * @return numofattacks
     */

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

    /**
     * <b>accessor</b>: Returns the number of successful attacks <br />
     * <p><b>Postcondition:</b> successattacks has been returned</p>
     * @return successattacks
     */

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
     * <b>accessor</b>: Returns the number of captures <br />
     * <p><b>Postcondition:</b> numofcaptures has been returned</p>
     * @return numofcaptures
     */

    public int getCaptures(){
        return numofcaptures;
    }

    /**
     * <b>transformer</b>: Sets the player's opponent <br />
     * <p><b>Postcondition:</b> the player's opponent has been set</p>
     */

    public void setOpponent(Player op){
        opponent=op;
    }

    /**
     * <b>accessor</b>: Returns the player's opponent <br />
     * <p><b>Postcondition:</b> opponent has been returned</p>
     * @return opponent
     */

    public Player getOpponent() {
        return opponent;
    }

    /**
     * <b>transformer</b>: Changes the value of hasCapturedFlag to true <br />
     * <p><b>Postcondition:</b> the value of hasCapturedFlag has been changed</p>
     */

    public void setHasCapturedFlag() {
        this.hasCapturedFlag = true;
    }

    /**
     * <b>accessor</b>: Returns hasCapturedFlag <br />
     * <p><b>Postcondition:</b> the value of hasCapturedFlag has been returned</p>
     */

    public boolean getHasCapturedFlag() {
        return hasCapturedFlag;
    }
}
