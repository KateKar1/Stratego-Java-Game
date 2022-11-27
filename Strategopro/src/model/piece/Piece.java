package model.piece;

public abstract class Piece {
    protected int posX,posY;
    /**
     * @return the position of x
     */

    public int getx() {
        return posX;
    }

    /**
     * @return the position of y
     */

    public int gety() {
        return posY;
    }

    /**
     *
     * @param x
     * @param y
     */

    public void setPosition(int x, int y){
        posX=x;
        posY=y;
    }



}
