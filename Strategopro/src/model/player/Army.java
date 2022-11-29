package model.player;

import model.piece.Piece;

import java.util.ArrayList;

/**
 * This class creates the Blue and the Red army and provides modification features.
 */

public class Army {

    private String name;
    private ArrayList<Piece> ArmyPieces;
    private ArrayList<Piece> DecreasedArmyPieces;

    /**
     *  Constructor
     * <b>Postcondition</b>Creates a new Army with 'name' name.
     * @param name
     */

    public Army(String name){
        this.name=name;
    }

    /**
     *<b>accessor</b>:Returns the name of the Army <br />
     *<p><b>Postcondition:</b> returns the name of the Army </p>
     * @return the name of the Army.
     */

    public String getName() {
        return name;
    }

    /**
     * <b>transformer</b>: sets the name of the Army to name <br />
     * <p><b>Postcondition:</b> the name of this Army is set to name</p>
     * @param name
     */

    public void setName(String name) {
        this.name = name;
    }

    /**
     *<b>transformer</b>: Sets a new army depending on if the name is Blue or Red <br />
     * <p><b>Postcondition:</b> Sets a new army</p>
     */

    public void setArmy(){

    }

    /**
     *<b>accessor</b>: Returns a new army <br />
     *<p><b>Postcondition:</b> Returns a new army</p>
     * @return the ArrayList ArmyPieces.
     */

    public ArrayList<Piece> getArmy(){
        return ArmyPieces;
    }

    /**
     *<b>transformer</b>: If the decreased Army mode is selected, this method sets a new Decreased Army <br />
     *<p><b>Postcondition:</b> Sets a new decreased army</p>
     */

    public void setDecreasedArmyPieces(){

    }

    /**
     *<b>accessor</b>: Returns a new Decreased Army <br />
     * <p><b>Postcondition:</b> Returns a new decreased Army</p>
     * @return an ArrayList DecreasedArmyPieces
     */

    public ArrayList<Piece> getDecreasedArmy(){
        return DecreasedArmyPieces;
    }

}
