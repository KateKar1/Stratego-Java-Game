package model.piece;

public abstract class MovablePiece implements Piece{

    protected int power;

    protected int x,y;

    MovablePiece(int power){
        this.power=power;
    }

    public int getPower() {
        return power;
    }


    public int getx(int x){
        return x;
    }


    public int gety(int y){
        return y;
    }

    public void setPosition(int x,int y){
        this.x = x;
        this.y = y;
    }
    @Override
    public int getx() {
        return 0;
    }

}
