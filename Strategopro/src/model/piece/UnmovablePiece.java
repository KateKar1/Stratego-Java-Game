package model.piece;

public abstract class UnmovablePiece implements Piece {

    protected int x,y;
    @Override
    public int getx() {
        return x;
    }
    @Override
    public int gety() {
        return y;
    }
    @Override
    public void setPosition(int x, int y) {

    }

}
