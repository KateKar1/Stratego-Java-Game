package model.piece;

public class EmptyTiles extends Piece{
    private int Posx,Posy;
    private static final String name = "EmptyTiles";
    private boolean forbittentiles = false;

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

    public boolean ForbittenTiles(int i,int j){
        if ((i == 3 && j == 2) || (i == 3 && j == 3) || (i == 3 && j == 6) || (i == 3 && j == 7) || (i == 4 && j == 2) || (i == 4 && j == 3) || (i == 4 && j == 6) || (i == 4 && j == 7)) {
            forbittentiles=true;
        }else{
            forbittentiles=false;
        }
        return forbittentiles;
    }
}
