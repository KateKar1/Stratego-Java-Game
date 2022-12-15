package model.piece;

import javax.swing.*;

/**
 * The class Mage represents a Movable Piece.
 */

public class Mage extends MovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Mage with power 9 and name 'Mage'.
     */

    public Mage() {
        super(9);
        name="Mage";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/mageR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/mageB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}
