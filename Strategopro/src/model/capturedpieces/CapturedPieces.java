package model.capturedpieces;

import model.piece.MovablePiece;
import model.piece.Piece;

import java.util.ArrayList;

/**
 * A class which stores all the defeated pieces of a player and some other methods.
 */

public class CapturedPieces {
    private int[] numofcaptpieces = new int[9];

    /**
     * An array list which stores all the captured pieces.
     */

    private ArrayList<Piece> CapturedPieces;

    public CapturedPieces(){
        CapturedPieces=new ArrayList<>();
    }

    /**
     * <b>accessor</b>:Returns the defeated pieces <br />
     * <p><b>Postcondition:</b> The defeated pieces have been returned </p>
     * @param x coordinate
     * @param y coordinate
     * @return a piece that has been previously defeated.
     */

    public void ReturnPiece (int x, int y){
    }

    /**
     * <b>transformer</b>:Adds pieces to Captured Pieces <br />
     * <p><b>Postcondition:</b> The pieces have been added </p>
     * @param piece
     */

    public void KillPiece (MovablePiece piece){
        CapturedPieces.add(piece);
    }

    public ArrayList<Piece> getCapturedPieces() {
        return CapturedPieces;
    }

    public void insert(Piece p){
        boolean flag=false;
        int pos=0;
        if(CapturedPieces.size()<9){
            for(int i=0;i<CapturedPieces.size();i++){
                if(CapturedPieces.get(i).getname()==p.getname()){
                    pos=i;
                    flag=true;
                }
            }
            if(flag){
                numofcaptpieces[pos]++;
            }
            else {
                CapturedPieces.add(p);
                numofcaptpieces[CapturedPieces.size()-1]=1;
            }
        }

    }

    public int[] getNumofcaptpieces() {
        return numofcaptpieces;
    }
}
