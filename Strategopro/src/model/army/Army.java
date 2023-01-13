package model.army;

import model.piece.*;
import model.piece.Piece;

import java.util.ArrayList;
import java.util.Collections;

/**
 * This class creates the Blue and the Red army and provides modification features.
 */

public class Army {

    private Piece Br1 = new BeastRider();
    private Piece Br2 = new BeastRider();
    private Piece Br3 = new BeastRider();
    private Piece Dr = new Dragon();
    private Piece Dw1 = new Dwarf();
    private Piece Dw2 = new Dwarf();
    private Piece Dw3 = new Dwarf();
    private Piece Dw4 = new Dwarf();
    private Piece Dw5 = new Dwarf();
    private Piece El1 = new Elf();
    private Piece El2 = new Elf();
    private Piece Fl = new Flag();
    private Piece Kn1 = new Knight();
    private Piece Kn2 = new Knight();
    private Piece Yeti1 = new Yeti();
    private Piece Yeti2 = new Yeti();
    private Piece LavaBeast1 = new LavaBeast();
    private Piece LavaBeast2 = new LavaBeast();
    private Piece Ma = new Mage();
    private Piece So1 = new Sorceress();
    private Piece So2 = new Sorceress();
    private Piece Sc1 = new Scout();
    private Piece Sc2 = new Scout();
    private Piece Sc3 = new Scout();
    private Piece Sc4 = new Scout();
    private Piece Sl = new Slayer();
    private Piece Tr1 = new Trap();
    private Piece Tr2 = new Trap();
    private Piece Tr3 = new Trap();
    private Piece Tr4 = new Trap();
    private Piece Tr5 = new Trap();
    private Piece Tr6 = new Trap();


    private String name;
    private ArrayList<Piece> ArmyPieces;
    private ArrayList<Piece> DecreasedArmyPieces;

    /**
     *  Constructor
     * <b>Postcondition</b>Creates a new Army with 'name' name.
     * @param name
     */

    public Army(String name){
        setName(name);
        setArmy();
        setIcons();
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
        ArmyPieces = new ArrayList<>();
        ArmyPieces.add(Br1);
        ArmyPieces.add(Br2);
        ArmyPieces.add(Br3);
        ArmyPieces.add(Dr);
        ArmyPieces.add(Dw1);
        ArmyPieces.add(Dw2);
        ArmyPieces.add(Dw3);
        ArmyPieces.add(Dw4);
        ArmyPieces.add(Dw5);
        ArmyPieces.add(El1);
        ArmyPieces.add(El2);
        ArmyPieces.add(Fl);
        ArmyPieces.add(Kn1);
        ArmyPieces.add(Kn2);
        if(name=="Blue"){
            ArmyPieces.add(Yeti1);
            ArmyPieces.add(Yeti2);
        }else{
            ArmyPieces.add(LavaBeast1);
            ArmyPieces.add(LavaBeast2);
        }
        ArmyPieces.add(Ma);
        ArmyPieces.add(So1);
        ArmyPieces.add(So2);
        ArmyPieces.add(Sc1);
        ArmyPieces.add(Sc2);
        ArmyPieces.add(Sc3);
        ArmyPieces.add(Sc4);
        ArmyPieces.add(Sl);
        ArmyPieces.add(Tr1);
        ArmyPieces.add(Tr2);
        ArmyPieces.add(Tr3);
        ArmyPieces.add(Tr4);
        ArmyPieces.add(Tr5);
        ArmyPieces.add(Tr6);
        Collections.shuffle(ArmyPieces);
    }

    /**
     *<b>accessor</b>: Returns a new army <br />
     *<p><b>Postcondition:</b> Returns a new army</p>
     * @return the ArrayList ArmyPieces.
     */

    public ArrayList<Piece> getPArmy(){
        return ArmyPieces;
    }

    /**
     *<b>transformer</b>: If the decreased Army mode is selected, this method sets a new Decreased Army <br />
     *<p><b>Postcondition:</b> Sets a new decreased army</p>
     */

    public void setDecreasedArmyPieces(){
        DecreasedArmyPieces.add(Dr);
        DecreasedArmyPieces.add(Ma);
        DecreasedArmyPieces.add(Kn1);
        DecreasedArmyPieces.add(Br1);
        DecreasedArmyPieces.add(So1);
        DecreasedArmyPieces.add(Dr);
        if(name=="blue"){
            ArmyPieces.add(Yeti1);
        }else{
            ArmyPieces.add(LavaBeast1);
        }
        DecreasedArmyPieces.add(El1);
        DecreasedArmyPieces.add(Dw1);
        DecreasedArmyPieces.add(Dw2);
        DecreasedArmyPieces.add(Sc1);
        DecreasedArmyPieces.add(Sc2);
        DecreasedArmyPieces.add(Sl);
        DecreasedArmyPieces.add(Tr1);
        DecreasedArmyPieces.add(Tr2);
        DecreasedArmyPieces.add(Tr3);
        DecreasedArmyPieces.add(Fl);
    }

    /**
     *<b>accessor</b>: Returns a new Decreased Army <br />
     * <p><b>Postcondition:</b> Returns a new decreased Army</p>
     * @return an ArrayList DecreasedArmyPieces
     */

    public ArrayList<Piece> getDecreasedArmy(){
        return DecreasedArmyPieces;
    }

    /**
     *<b>transformer</b>: Sets the images and the hidden images of the army <br />
     * <p><b>Postcondition:</b> They have been set</p>
     */

    public void setIcons(){
        for (int i = 0;i < ArmyPieces.size();i++){
            ArmyPieces.get(i).SetImage(name);
            ArmyPieces.get(i).setHiddenimage(name);
        }
    }

}
