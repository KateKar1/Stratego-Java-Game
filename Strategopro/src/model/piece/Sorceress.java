package model.piece;

public class Sorceress extends MovablePiece{

    Sorceress() {
        super(6);
    }

    @Override
    public int gety() {

        return super.y;
    }

    @Override
    public void setPosition(int x, int y) {
        super.x = x;
        super.y = y;
    }
}
