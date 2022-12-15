package model.piece;

import javax.swing.*;

/**
 * The class Dwarf represents a Special Movable Piece.
 */

public class Dwarf extends SpecialMovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Dwarf with power 3 and name 'Dwarf'.
     */

    public Dwarf(){
        super(3);
        name="Dwarf";
    }

    /**
     * <b>transformer</b>:Destroys a trap <br />
     * <b>Precondition</b>If number of traps in not zero.
     * <b>Postcondition</b>The trap has been destroyed.
     */

    @Override
    public void SpecialPower() {

    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/dwarfR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/dwarfB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}
