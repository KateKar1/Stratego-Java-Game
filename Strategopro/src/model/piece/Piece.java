package model.piece;

import javax.swing.*;

/**
 * The class Piece represents all the pieces in the game and has some useful methods.
 */

public abstract class Piece {

    /**
     * private field power represents the power of each piece in the game.
     */
    private int power;

    /**
     * protected field image represents the image of each piece in the game.
     */

    protected ImageIcon image;

    /**
     * protected field Hiddenimage represents the hidden image of each piece in the game.
     */
    protected ImageIcon Hiddenimage;

    /**
     * private field colour represents the colour of each piece in the game.
     */

    private String colour;

    /**
     * protected field name represents the name of each piece in the game.
     */

    protected String name;

    /**
     *<b>accessor</b>:Returns the name of each piece <br />
     *<p><b>Postcondition:</b> returns the name </p>
     * @return name
     */

    public String getname(){
        return name;
    }

    /**
     *<b>transformer</b>:Sets the image of each piece <br />
     *<p><b>Postcondition:</b> the image has been set </p>
     */

    public void SetImage(String color){
        this.colour=color;
    }

    /**
     *<b>accessor</b>:Returns the image of each piece <br />
     *<p><b>Postcondition:</b> returns the image </p>
     * @return image
     */

    public ImageIcon GetImage(){
        return image;
    }

    /**
     *<b>transformer</b>:Sets the hidden image of each piece <br />
     *<p><b>Postcondition:</b> the hidden image has been set </p>
     */

    public void setHiddenimage(String color) {
        if (color == "Blue") {
            Hiddenimage = new ImageIcon("src/resources/bluepieces/blueHidden.png");
        }else if(color == "Red"){
            Hiddenimage = new ImageIcon("src/resources/redpieces/redHidden.png");
        }
    }

    /**
     *<b>accessor</b>:Returns the hidden image of each piece <br />
     *<p><b>Postcondition:</b> the hidden image has been returned </p>
     * @return Hiddenimage
     */

    public ImageIcon getHiddenimage() {
        return Hiddenimage;
    }

    /**
     *<b>accessor</b>:Returns the power of each piece <br />
     *<p><b>Postcondition:</b> the power of each piece has been returned </p>
     * @return power
     */

    public int getPower(){
        return power;
    }

    /**
     *<b>transformer</b>:Sets the colour of each piece <br />
     *<p><b>Postcondition:</b> the colour has been set </p>
     */

    public void setColour(String c){
        colour=c;
    }

    /**
     *<b>accessor</b>:Returns the colour of each piece <br />
     *<p><b>Postcondition:</b> the colour of each piece has been returned </p>
     * @return colour
     */

    public String getColour(){
        return colour;
    }

}
