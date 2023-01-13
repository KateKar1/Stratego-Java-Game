package model.capturedpieces;

import model.piece.MovablePiece;
import model.piece.Piece;

import java.util.ArrayList;

/**
 * A class which stores all the defeated pieces of a player and some other methods.
 */

public class CapturedPieces {

    /**
     * An array which stores the number of captured pieces.
     */
    private int[] numofcaptpieces = new int[9];

    /**
     * An array list which stores all the captured pieces.
     */

    private ArrayList<Piece> CapturedPieces;

    /**
     * Constructor
     */

    public CapturedPieces(){
        CapturedPieces=new ArrayList<>();
    }

    /**
     *<b>accessor</b>: Returns the array list CapturedPieces <br />
     * <p><b>Postcondition:</b> Returns CapturedPieces</p>
     * @return CapturedPieces
     */

    public ArrayList<Piece> getCapturedPieces() {
        return CapturedPieces;
    }

    /**
     * This method takes a piece variable p. It searches for the p through the Captured Pieces array list.
     * If it finds p in the captured pieces it increases the numofcaptpieces for this piece,
     * else it adds p to the captured pieces array list.
     * @param p
     */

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

    /**
     *<b>accessor</b>: Returns the number of captured pieces <br />
     * <p><b>Postcondition:</b> Returns the number of captured pieces</p>
     * @return numofcaptpieces
     */

    public int[] getNumofcaptpieces() {
        return numofcaptpieces;
    }
}
