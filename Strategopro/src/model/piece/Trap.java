package model.piece;

import javax.swing.*;

/**
 * The class Trap represents an Unmovable Piece.
 */

public class Trap extends UnmovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Trap with name 'Trap'.
     */

    public Trap(){
        name="Trap";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/trapR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/trapB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }


}
