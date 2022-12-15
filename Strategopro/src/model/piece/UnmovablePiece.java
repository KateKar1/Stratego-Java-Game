package model.piece;

public abstract class UnmovablePiece extends Piece {

    /**
     * Constructor
     */

    public UnmovablePiece(){
    }

    public int getx() {
        return posX;
    }

    public int gety() {
        return posY;
    }

    public void setPosition(int x, int y) {
        this.posX=x;
        this.posY=y;
    }

}
