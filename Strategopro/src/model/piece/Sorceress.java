package model.piece;

import javax.swing.*;

/**
 * The class Sorceress represents a Movable Piece.
 */

public class Sorceress extends MovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Sorceress with power 6 and name 'Sorceress'.
     */

    public Sorceress() {
        super(6);
        name="Sorceress";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/sorceressR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/sorceressB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }

}
