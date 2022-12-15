package model.piece;

import javax.swing.*;

/**
 * The class Flag represents an Unmovable Piece.
 */

public class Flag extends UnmovablePiece {

    /**
     * The variable claimed is true when the flag is claimed by the opponent and false when it's not.
     */
    private boolean claimed;

    /**
     * Constructor
     *  <b>Postcondition</b>Creates a new Flag with name 'Flag'.
     */

    public Flag(){
        claimed=false;
        name="Flag";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/flagR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/flagB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}

