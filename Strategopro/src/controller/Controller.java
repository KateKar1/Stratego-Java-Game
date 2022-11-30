package controller;

import board.Board;
import model.player.Player;
import model.player.Army;
import model.turn.Turn;

/**
 * Controller is the class which controls all the other classes
 * and operations of the game
 * @author Katerina Karintzi
 */

public class Controller {

    private int round;
    private Player P1,P2;
    private Army A1,A2;
    private Board GAMEBOARD;
    private Turn t1;
    private Turn nextplayer = new Turn();

    /**
     * Constructor
     * <p><b>Postcondition:</b> Creates a new Controller Object and sets all the all the values for the game to start</p>
     */

    public Controller(){
        GAMEBOARD=new Board();
        A1=new Army("Blue");
        A2=new Army("Red");
        P1=new Player("p1",A1);
        P2=new Player("p2",A2);
        A1.setArmy();
        A2.setArmy();
        t1=new Turn();


    }

    /**
     * Constructor
     * <p><b>Postcondition:</b> Creates a new Controller Object with mode Decreased Army</p>
     */

    public Controller(int mode){
        GAMEBOARD=new Board();
        A1=new Army("Blue");
        A2=new Army("Red");
        P1=new Player("p1",A1);
        P2=new Player("p2",A2);
        A1.setDecreasedArmyPieces();
        A2.setDecreasedArmyPieces();
        t1=new Turn();
        setround(1);
    }

    /**
     * <b>transformer</b>: It sets the round of the number<br />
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

//    Board B1 = new Board(A1);



















}
