package controller;

import model.board.Board;
import model.piece.EmptyTiles;
import model.piece.MovablePiece;
import model.piece.Piece;
import model.player.Player;
import model.army.Army;
import model.turn.Turn;
import view.GraphicUI;

/**
 * Controller is the class which controls all the other classes
 * and operations of the game
 * @author Katerina Karintzi
 */

public class Controller {

    private int round;
    private Player P1,P2;
    private Board GAMEBOARD;
    private Turn turn;

    private GraphicUI g;

    /**
     * Constructor
     * <p><b>Postcondition:</b> Creates a new Controller Object and sets all the all the values for the game to start</p>
     */

    public Controller(){

        P1=new Player("Red");
        P2=new Player("Blue");
        P1.setOpponent(P2);
        P2.setOpponent(P1);
        turn=new Turn(P1);
        GAMEBOARD=new Board(P1,P2);

    }

    /**
     * Constructor
     * <p><b>Postcondition:</b> Creates a new Controller Object with mode Decreased Army</p>
     */

//    public Controller(int mode){
//
//        P1=new Player("p1");
//        P2=new Player("p2");
//        GAMEBOARD=new Board(P1,P2);
//        turn=new Turn(P1);
//        setround(1);
//    }

    /**
     * <b>transformer</b>: It sets the number of the round<br />
     * <b>Postcondition</b>The number of the round has been set.
     * @param round
     */

    public void setround(int round){
        this.round=round;
    }

    /**
     * <b>accessor</b>: It returns the number of the round <br />
     * <b>Postcondition</b>The number of the round has been returned.
     */

    public int getround(){
        return round;
    }

    /**
     * <b>accessor</b>:It changes the turn <br />
     * @param PlayerID
     * @return the current PlayerID
     */

    public Player ChangeTurn(Player PlayerID){

        return PlayerID;
    }

    /**
     * <b>transformer</b>:It ends the game <br />
     * <p><b>Postcondition:</b> the game has ended
     */

    public void EndGame(){

    }

    /**
     * <b>transformer</b>:It begins the game <br />
     * <p><b>Postcondition:</b> the game has begun
     */
    public void StartGame(){

    }

    /**
     * <b>accessor</b>: Returns player 1 <br />
     * <p><b>Postcondition:</b> the player has been returned
     * @return player 1
     */

    public Player getPlayer1(){
        return P1;
    }

    /**
     * <b>accessor</b>: Returns player 2 <br />
     * <p><b>Postcondition:</b> the player has been returned
     * @return player 2
     */

    public Player getPlayer2(){
        return P2;
    }

    /**
     * <b>accessor</b>: Returns the gameboard<br />
     * <p><b>Postcondition:</b> the gameboard has been returned
     * @return gameboard
     */
    public Board getBoard(){
        return GAMEBOARD;
    }

    /**
     * <b>accessor</b>: Returns the turn<br />
     * <p><b>Postcondition:</b> the turn has been returned
     * @return turn
     */

    public Turn getTurn() {
        return turn;
    }

    /**
     * <b>observer</b>:Returns if the piece that attacks the opponent has won. <br />
     * <b>Postcondition:</b> returns if the piece has won.
     * @param op ( opponent )
     * @return true if the piece that makes the attack has higher power and false otherwise.
     */

    public int GreaterPow (Piece current, Piece op) {
        if (current.getPower() == op.getPower()) {
            return 0;
        } else if (current.getPower() > op.getPower()){
            return 1;
        } else if (current.getPower() < op.getPower()) {
            return -1;
        }
        return 100;
    }

}


