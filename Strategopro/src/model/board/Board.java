package model.board;

/**
 * This class creates the Board.
 */

import model.army.Army;
import model.piece.EmptyTiles;
import model.piece.MovablePiece;
import model.piece.Piece;
import model.player.Player;

import java.awt.*;

public class Board {

    /**
     * Constructor
     * <b>Postcondition</b> A Board Object has been created with Red and Blue Army  .
     */
    Piece B[][];
    protected int PosMoves[][]=new int[4][2];
    public Board(Player p1,Player p2){
        B = new Piece[8][10];
//        for(int i=0;i<3;i++) {
//            for (int j = 0; j < 10; j++) {
//                B[i][j] = new Piece();
//            }
//        }
        setBoard(p1,p2);
    }

    public void setBoard(Player p1,Player p2){
        int counter=0;
        for(int i=0; i<3; i++) {
            for (int j = 0; j < 10; j++) {
                B[i][j] = p1.getArmy().getPArmy().get(counter);
                System.out.println("Piece:"+B[i][j].getname());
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
                B[i][j] = p2.getArmy().getPArmy().get(counter);
                counter++;
            }
        }
    }

    public Piece[][] getBoard(){
        return B;
    }
    public void switchBoard(int i,int j,int x,int y){
        System.out.println("Piece 1:" + B[i][j].getname() + "Piece 2:" + B[x][y].getname());
        Piece temp = B[i][j];
        B[i][j] = B[x][y];
        B[x][y] = temp;
        System.out.println("Piece 1:" + B[i][j].getname() + "Piece 2:" + B[x][y].getname());
    }
    /**
     * <b>observer</b>:Observes if an array on the board is forbitten or not <br />
     * <b>Postcondition</b> it returns true if the area is forbitten and false if it's not .
     * @return true
     */


    public String OutOfBounds(int x,int y){
        for(int i=1; i<8; i++){
            if(x==0){
                if(y==i){
                    return "UP";
                }
            }
        }
        for(int i=1; i<8; i++){
            if(x==8){
                if(y==i){
                    return "DOWN";
                }
            }
        }
        for(int i=1; i<8; i++){
            if(y==0){
                if(x==i){
                    return "LEFT";
                }
            }
        }
        for(int i=1; i<8; i++){
            if(y==8){
                if(x==i){
                    return "RIGHT";
                }
            }
        }
        if(x==0 && y==0){
            return "TOPLCORNER";
        }
        if(x==0 && y==8){
            return "TOPRCORNER";
        }
        if(x==8 && y==0){
            return "DOWNLCORNER";
        }
        if(x==8 && y==8){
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
        switch (OutOfBounds(x,y)){
            case "UP":
                PosMoves[0][0]= Integer.parseInt(null);
                PosMoves[0][1]= Integer.parseInt(null);
                PosMoves[1][0]=x;
                PosMoves[1][1]=y+1;
                PosMoves[2][0]=x+1;
                PosMoves[2][1]=y;
                PosMoves[3][0]=x;
                PosMoves[3][1]=y-1;
                break;

            case "DOWN":
                PosMoves[0][0]=x-1;
                PosMoves[0][1]=y;
                PosMoves[1][0]=x;
                PosMoves[1][1]=y+1;
                PosMoves[2][0]= Integer.parseInt(null);
                PosMoves[2][1]= Integer.parseInt(null);
                PosMoves[3][0]=x;
                PosMoves[3][1]=y-1;
                break;

            case "LEFT":
                PosMoves[0][0]=x-1;
                PosMoves[0][1]=y;
                PosMoves[1][0]=x;
                PosMoves[1][1]=y+1;
                PosMoves[2][0]=x+1;
                PosMoves[2][1]=y;
                PosMoves[3][0]= Integer.parseInt(null);
                PosMoves[3][1]= Integer.parseInt(null);
                break;

            case "RIGHT":
                PosMoves[0][0]=x-1;
                PosMoves[0][1]=y;
                PosMoves[1][0]= Integer.parseInt(null);
                PosMoves[1][1]= Integer.parseInt(null);
                PosMoves[2][0]=x+1;
                PosMoves[2][1]=y;
                PosMoves[3][0]=x;
                PosMoves[3][1]=y-1;
                break;

            case "TOPLCORNER":
                PosMoves[0][0]= Integer.parseInt(null);
                PosMoves[0][1]= Integer.parseInt(null);
                PosMoves[1][0]=x;
                PosMoves[1][1]=y+1;
                PosMoves[2][0]=x+1;
                PosMoves[2][1]=y;
                PosMoves[3][0]= Integer.parseInt(null);
                PosMoves[3][1]= Integer.parseInt(null);
                break;

            case "TOPRCORNER":
                PosMoves[0][0]= Integer.parseInt(null);
                PosMoves[0][1]= Integer.parseInt(null);
                PosMoves[1][0]= Integer.parseInt(null);
                PosMoves[1][1]= Integer.parseInt(null);
                PosMoves[2][0]=x+1;
                PosMoves[2][1]=y;
                PosMoves[3][0]=x;
                PosMoves[3][1]=y-1;
                break;

            case "DOWNLCORNER":
                PosMoves[0][0]=x-1;
                PosMoves[0][1]=y;
                PosMoves[1][0]=x;
                PosMoves[1][1]=y+1;
                PosMoves[2][0]= Integer.parseInt(null);
                PosMoves[2][1]= Integer.parseInt(null);
                PosMoves[3][0]= Integer.parseInt(null);
                PosMoves[3][1]= Integer.parseInt(null);
                break;

            case "DOWNRCORNER":
                PosMoves[0][0]=x-1;
                PosMoves[0][1]=y;
                PosMoves[1][0]= Integer.parseInt(null);
                PosMoves[1][1]= Integer.parseInt(null);
                PosMoves[2][0]= Integer.parseInt(null);
                PosMoves[2][1]= Integer.parseInt(null);
                PosMoves[3][0]=x;
                PosMoves[3][1]=y-1;
                break;

            case "NOT":
                PosMoves[0][0]=x-1;
                PosMoves[0][1]=y;
                PosMoves[1][0]=x;
                PosMoves[1][1]=y+1;
                PosMoves[2][0]=x+1;
                PosMoves[2][1]=y;
                PosMoves[3][0]=x;
                PosMoves[3][1]=y-1;

        }
        return PosMoves;
    }

}
