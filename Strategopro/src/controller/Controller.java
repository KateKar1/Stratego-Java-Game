package controller;

import model.Board;
import model.player.Player;
import model.player.Army;
import model.turn.Turn;

/**
 * Controller is the class which controls all the other classes
 * and operations of the game
 * @author Katerina Karintzi
 */

public class Controller {
    private Player P1,P2;
    private Army A1,A2;
    private Board GAMEBOARD;
    private Turn t1;

    Controller(){
        GAMEBOARD=new Board();
        A1=new Army("Blue");
        A2=new Army("Red");
        P1=new Player("p1",A1);
        P2=new Player("p2",A2);
        A1.setArmy();
        A2.setArmy();
        t1=new Turn();

    }







}
