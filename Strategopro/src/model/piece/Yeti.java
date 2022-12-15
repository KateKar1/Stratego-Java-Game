package model.piece;

import javax.swing.*;

/**
 * The class Yeti represents a Movable Piece, member of the blue Army.
 */

public class Yeti extends Beast{

    private static final String color="Blue";

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Yeti with power 5 and name 'Yeti'.
     */

    public Yeti() {
        super(color);
        name="Yeti";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/yeti.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}
