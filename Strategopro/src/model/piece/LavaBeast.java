package model.piece;

import javax.swing.*;

/**
 * The class LavaBeast represents a Movable Piece, member of the red Army.
 */

public class LavaBeast extends Beast {

    private static final String color="Red";

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new LavaBeast with power 5, name 'LavaBeast' and colour 'red'.
     */

    public LavaBeast() {
        super(color);
        name="LavaBeast";
    }

    @Override
    public void SetImage(String color) {
        //if(this.color == "Red"){
            image = new ImageIcon("src/resources/redpieces/lavaBeast.png");
       // }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}

