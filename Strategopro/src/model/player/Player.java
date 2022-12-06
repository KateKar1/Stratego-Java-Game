package model.player;

/**
 * This class creates a new player
 */

public class Player {
    private String name;
    private Army army;

    private boolean hasplayed;

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Player with 'name' name and 'team' team.
     * @param name
     * @param army
     */

    public Player(String name, Army army){
        this.name=name;
        this.army=army;
        hasplayed=false;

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
     * <p><b>Postcondition:</b> the army has been returned new army</p>
     * @return the army
     */

    public Army getArmy(){
        return army;
    }
}
