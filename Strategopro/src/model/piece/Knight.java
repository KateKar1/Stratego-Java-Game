package model.piece;

import javax.swing.*;

/**
 * The class Knight represents a Movable Piece.
 */
public class Knight extends MovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Knight with power 8 and name 'Knight'.
     */

    public Knight() {
        super(8);
        name="Knight";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/knightR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/knightB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}

