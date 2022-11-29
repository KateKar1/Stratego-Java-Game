package model.player;

/**
 * This class creates a new player
 */

public class Player {
    private String name;
    private Army team;

    private boolean hasplayed;

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Player with 'name' name and 'team' team.
     * @param name
     * @param team
     */

    public Player(String name, Army team){
        this.name=name;
        this.team=team;
        hasplayed=false;

    }

    /**
     * <b>observer</b>: Changes the value of has played variable to true  <br />
     * <p><b>Postcondition:</b> the value of has played has been changed to true </p>
     */

    public void Played(){

    }




}
