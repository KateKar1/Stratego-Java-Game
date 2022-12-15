package model.piece;

import javax.swing.*;

/**
 * The class Dragon represents a movable piece.
 */

public class Dragon extends MovablePiece {

    /**
     * Constructor
     *  <b>Postcondition</b>Creates a new Dragon with power 10 and name 'Dragon'.
     */

    public Dragon() {
        super(10);
        name = "Dragon";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/dragonR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/dragonB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}
