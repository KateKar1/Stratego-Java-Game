package model.piece;

import javax.swing.*;

/**
 * The class Slayer represents a Special Movable Piece.
 */

public class Slayer extends SpecialMovablePiece{

    /**
     * Constructor
     * <b>Postcondition</b>Creates a new Slayer with power 1 and name 'Slayer'.
     */

    public Slayer() {
        super(1);
        name="Slayer";
    }

    /**
     * <b>transformer</b>:Kills the Dragon if he attacks first<br />
     * <b>Precondition</b>The Dragon is not killed.
     * <b>Postcondition</b>The Dragon has been killed.
     */

    @Override
    public void SpecialPower() {

    }

    @Override
    public void SetImage(String color) {
        if(color == "Red"){
            image = new ImageIcon("src/resources/redpieces/slayerR.png");
        }else if (color == "Blue"){
            image = new ImageIcon("src/resources/bluepieces/slayerB.png");
        }
    }

    @Override
    public ImageIcon GetImage() {
        return this.image;
    }
}
