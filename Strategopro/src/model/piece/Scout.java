package model.piece;

import javax.swing.*;

/**
 * The class Scout represents a Special Movable Piece.
 */

public class Scout extends SpecialMovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Scout with power 2 and name 'Scout'.
     */

    public Scout() {
        super(2);
        name="Scout";
    }

    /**
     * <b>transformer</b>:Moves more than one block at one time <br />
     * <b>Postcondition</b>The Scout has moved more than one block at one time.
     */

    @Override
    public void SpecialPower() {

    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/scoutR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/scoutB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}
