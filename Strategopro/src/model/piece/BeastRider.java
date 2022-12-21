package model.piece;

import javax.swing.*;
import java.awt.*;

/**
 * The class BeastRider represents a movable piece.
 */

public class BeastRider extends MovablePiece{

    /**
     * Constructor
     *  <b>Postcondition</b>Creates a new BeastRider with power 7 and name 'BeastRider'.
     */

    public BeastRider(){
        super(7);
        name="BeastRider";
    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/beastRiderR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/beastRiderB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }



}
