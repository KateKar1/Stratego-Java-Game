package model.piece;

import javax.swing.*;

/**
 * The class Elf represents a Movable Piece.
 */

public class Elf extends MovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Elf with power 4 and name 'Elf'.
     */
    public Elf() {
        super(4);
        name="Elf";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/elfR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/elfB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }

}
