package model.piece;

import javax.swing.*;

/**
 * The class Piece represents all the pieces in the game and has some useful methods.
 */

public abstract class Piece {

    private int power;

    /**
     * protected field image represents the image of each piece in the game.
     */

    protected ImageIcon image;

    protected ImageIcon Hiddenimage;

    /**
     * protected fields posX and posY represent the coordinates x and y of each piece in the game.
     */
    protected int posX,posY;

    /**
     * private field colour represents the colour of each piece in the game.
     */

    private String colour;

    /**
     * protected field name represents the name of each piece in the game.
     */

    protected String name;

    /**
     *<b>accessor</b>:Returns the x coordinate of each piece <br />
     *<p><b>Postcondition:</b> returns the x </p>
     * @return posX
     */

    public int getx() {
        return posX;
    }

    /**
     *<b>accessor</b>:Returns the y coordinate of each piece <br />
     *<p><b>Postcondition:</b> returns the y </p>
     * @return posY
     */

    public int gety() {
        return posY;
    }

    /**
     *<b>transformer</b>:Sets the position of each piece <br />
     *<p><b>Postcondition:</b> The position has been set </p>
     * @param x (x coordinate)
     * @param y (y coordinate)
     */

    public void setPosition(int x, int y){
        posX=x;
        posY=y;
    }

    /**
     *<b>accessor</b>:Returns the name of each piece <br />
     *<p><b>Postcondition:</b> returns the name </p>
     * @return name
     */

    public String getname(){
        return name;
    }

    public void SetImage(String color){
        this.colour=color;
    }

    public ImageIcon GetImage(){
        return image;
    }

    public void setHiddenimage(String color) {
        if (color == "Blue") {
            Hiddenimage = new ImageIcon("src/resources/bluepieces/blueHidden.png");
        }else if(color == "Red"){
            Hiddenimage = new ImageIcon("src/resources/redpieces/redHidden.png");
        }
    }

    public ImageIcon getHiddenimage() {
        return Hiddenimage;
    }

    public int getPower(){
        return power;
    }

    public void setColour(String c){
        colour=c;
    }

    public String getColour(){
        return colour;
    }


}
