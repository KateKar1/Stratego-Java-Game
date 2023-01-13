package model.board;

import model.piece.EmptyTiles;
import model.piece.Piece;
import model.player.Player;

/**
 * This class creates the Board.
 **/
public class Board {

    /**
     * A Piece variable that represents the Board of the game.
     */

    Piece B[][];

    /**
     * An array which represents each piece's possible moves.
     */
    protected int PosMoves[][]=new int[4][2];

    /**
     * Constructor
     * <b>Postcondition</b> A Board Object has been created with Red and Blue Army .
     * @param p1 player 1
     * @param p2 player 2
     */

    public Board(Player p1,Player p2){
        B = new Piece[8][10];
        setBoard(p1,p2);
    }

    /**
     *<b>transformer</b>: Sets the game Board <br />
     * <p><b>Postcondition:</b> The board has been set</p>
     */

    public void setBoard(Player p1,Player p2){
        int counter=0;
        for(int i=0; i<3; i++) {
            for (int j = 0; j < 10; j++) {
                B[i][j] = p2.getArmy().getPArmy().get(counter);
                B[i][j].setColour("Blue");
                B[i][j].setHiddenimage("Blue");
                counter++;
            }
        }
        counter=0;
        for(int i=3; i<5; i++) {
            for (int j = 0; j < 10; j++) {
                Piece et = new EmptyTiles();
                B[i][j] = et;
                counter++;
            }
        }
        counter=0;
        for(int i=5; i<8; i++) {
            for (int j = 0; j < 10; j++) {
                B[i][j] = p1.getArmy().getPArmy().get(counter);
                B[i][j].setColour("Red");
                B[i][j].setHiddenimage("Red");
                counter++;
            }
        }
    }

    /**
     *<b>accessor</b>: Returns the board <br />
     * <p><b>Postcondition:</b> The board has been returned</p>
     * @return B Board
     */

    public Piece[][] getBoard(){
        return B;
    }

    /**
     * Switches pieces positions on the board.
     * @param i piece 1 coordinate x
     * @param j piece 1 coordinate y
     * @param x piece 2 coordinate x
     * @param y piece 2 coordinate y
     */
    public void switchBoard(int i,int j,int x,int y){
        Piece temp = B[i][j];
        B[i][j] = B[x][y];
        B[x][y] = temp;
    }

    /**
     *<b>transformer</b>: Sets the array with the possible moves <br />
     * <p><b>Postcondition:</b> Sets the array with the possible moves</p>
     */

    private void setPosMoves(int x,int y){
        PosMoves[0][0]=x-1;
        PosMoves[0][1]=y;
        PosMoves[1][0]=x;
        PosMoves[1][1]=y+1;
        PosMoves[2][0]=x+1;
        PosMoves[2][1]=y;
        PosMoves[3][0]=x;
        PosMoves[3][1]=y-1;
    }

    /**
     *<b>accessor</b>: Returns the array with the possible moves <br />
     * <p><b>Postcondition:</b> Returns the array with the possible moves</p>
     * @return PosMoves
     */

    private int[][] getPosMoves(){
        return PosMoves;
    }

    /**
     * It checks if an area of the board is out of bounds.
     * @param x
     * @param y
     * @return the location of the area that is out of bounds.
     */

    public String OutOfBounds(int x,int y){
        for(int i=1; i<9; i++){
            if(x==0){
                if(y==i){
                    return "UP";
                }
            }
        }
        for(int i=1; i<9; i++){
            if(x==7){
                if(y==i){
                    return "DOWN";
                }
            }
        }
        for(int i=1; i<7; i++){
            if(y==0){
                if(x==i){
                    return "LEFT";
                }
            }
        }
        for(int i=1; i<7; i++){
            if(y==9){
                if(x==i){
                    return "RIGHT";
                }
            }
        }
        if(x==0 && y==0){
            return "TOPLCORNER";
        }
        if(x==0 && y==9){
            return "TOPRCORNER";
        }
        if(x==7 && y==0){
            return "DOWNLCORNER";
        }
        if(x==7 && y==9){
            return "DOWNRCORNER";
        }
        return "NOT";
    }

    /**
     * <b>accessor</b>:Returns the possible moves of each piece <br />
     * <b>Postcondition:</b> returns the possible moves.
     * @param x coordinate
     * @param y coordinate
     * @return an array with the coordinates x and y of the possible moves.
     */

    public int[][] PossibleMoves(int x,int y) {
        int[][] PosMovesUD = new int[3][2];
        int[][] PosMovesC = new int[2][2];
        setPosMoves(x,y);
        if(OutOfBounds(x,y)=="UP") {
            PosMovesUD[0][0] = PosMoves[1][0];
            PosMovesUD[0][1] = PosMoves[1][1];
            PosMovesUD[1][0] = PosMoves[2][0];
            PosMovesUD[1][1] = PosMoves[2][1];
            PosMovesUD[2][0] = PosMoves[3][0];
            PosMovesUD[2][1] = PosMoves[3][1];
            return PosMovesUD;
        }else if (OutOfBounds(x,y)=="DOWN") {
            PosMovesUD[0][0]=PosMoves[0][0];
            PosMovesUD[0][1]=PosMoves[0][1];
            PosMovesUD[1][0]=PosMoves[1][0];
            PosMovesUD[1][1]=PosMoves[1][1];
            PosMovesUD[2][0]=PosMoves[3][0];
            PosMovesUD[2][1]=PosMoves[3][1];
            return PosMovesUD;
        }else if (OutOfBounds(x,y)=="LEFT") {
            PosMovesUD[0][0]=PosMoves[0][0];
            PosMovesUD[0][1]=PosMoves[0][1];
            PosMovesUD[1][0]=PosMoves[1][0];
            PosMovesUD[1][1]=PosMoves[1][1];
            PosMovesUD[2][0]=PosMoves[2][0];
            PosMovesUD[2][1]=PosMoves[2][1];
            return PosMovesUD;
        }else if (OutOfBounds(x,y)=="RIGHT") {
            PosMovesUD[0][0]=PosMoves[0][0];
            PosMovesUD[0][1]=PosMoves[0][1];
            PosMovesUD[1][0]=PosMoves[2][0];
            PosMovesUD[1][1]=PosMoves[2][1];
            PosMovesUD[2][0]=PosMoves[3][0];
            PosMovesUD[2][1]=PosMoves[3][1];
            return PosMovesUD;
        }else if (OutOfBounds(x,y)=="TOPLCORNER") {
            PosMovesC[0][0]=PosMoves[1][0];
            PosMovesC[0][1]=PosMoves[1][1];
            PosMovesC[1][0]=PosMoves[2][0];
            PosMovesC[1][1]=PosMoves[2][1];
            return PosMovesC;
        }else if (OutOfBounds(x,y)=="TOPRCORNER") {
            PosMovesC[0][0]=PosMoves[2][0];
            PosMovesC[0][1]=PosMoves[2][1];
            PosMovesC[1][0]=PosMoves[3][0];
            PosMovesC[1][1]=PosMoves[3][1];
            return PosMovesC;
        }else if (OutOfBounds(x,y)=="DOWNLCORNER") {
            PosMovesC[0][0]=PosMoves[0][0];
            PosMovesC[0][1]=PosMoves[0][1];
            PosMovesC[1][0]=PosMoves[1][0];
            PosMovesC[1][1]=PosMoves[1][1];
            return PosMovesC;
        }else if (OutOfBounds(x,y)=="DOWNRCORNER") {
            PosMovesC[0][0]=PosMoves[0][0];
            PosMovesC[0][1]=PosMoves[0][1];
            PosMovesC[1][0]=PosMoves[3][0];
            PosMovesC[1][1]=PosMoves[3][1];
            return PosMovesC;
        }else if (OutOfBounds(x,y)=="NOT"){
                return getPosMoves();
        }
        return null;
    }

    /**
     * Checks if a move is possible or not
     * @param x
     * @param y
     * @param x2
     * @param y2
     * @return true if a move is possible and false if it's not
     */

    public boolean IsPossibleMove(int x, int y, int x2, int y2){
        if(OutOfBounds(x,y)=="UP" || OutOfBounds(x,y)=="DOWN" || OutOfBounds(x,y)=="LEFT" || OutOfBounds(x,y)=="RIGHT"){
            if(PossibleMoves(x,y)[0][0] == x2 && PossibleMoves(x,y)[0][1] == y2){
                return true;
            }else if (PossibleMoves(x,y)[1][0] == x2 && PossibleMoves(x,y)[1][1] == y2){
                return true;
            }else if (PossibleMoves(x,y)[2][0] == x2 && PossibleMoves(x,y)[2][1] == y2){
                return true;
            }
        }else if(OutOfBounds(x,y)=="TOPLCORNER" || OutOfBounds(x,y)=="TOPRCORNER" || OutOfBounds(x,y)=="DOWNLCORNER" || OutOfBounds(x,y)=="DOWNRCORNER"){
            if(PossibleMoves(x,y)[0][0] == x2 && PossibleMoves(x,y)[0][1] == y2){
                return true;
            }else if (PossibleMoves(x,y)[1][0] == x2 && PossibleMoves(x,y)[1][1] == y2) {
                return true;
            }
        }else if(OutOfBounds(x,y)=="NOT"){
            if(PossibleMoves(x,y)[0][0] == x2 && PossibleMoves(x,y)[0][1] == y2){
                return true;
            }else if (PossibleMoves(x,y)[1][0] == x2 && PossibleMoves(x,y)[1][1] == y2){
                return true;
            }else if (PossibleMoves(x,y)[2][0] == x2 && PossibleMoves(x,y)[2][1] == y2){
                return true;
            }else if (PossibleMoves(x,y)[3][0] == x2 && PossibleMoves(x,y)[3][1] == y2){
                return true;
            }
        }
        return false;
    }

}
