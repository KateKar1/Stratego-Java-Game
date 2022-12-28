package view;

import com.sun.xml.internal.messaging.saaj.soap.ver1_2.Body1_2Impl;
import controller.Controller;
import model.army.Army;
import model.piece.BeastRider;
import model.piece.EmptyTiles;
import model.piece.MovablePiece;
import model.turn.Turn;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
//import java.awt.event.MouseEvent;
//import java.awt.event.MouseListener;
//import java.io.IOException;
//import java.util.Arrays;
//import java.util.Objects;
//import java.util.logging.Level;
//import java.util.logging.Logger;
import model.turn.Turn;

/**
 * This class creates the jbuttons
 */
public class GraphicUI extends JFrame implements ActionListener {

    private ImageIcon img, newimg;
    private JButton B;
    private int posX1,posY1,posX2,posY2;
    private JButton[][] buttons;
    private JButton S1, S2;
    private Controller controller;
    private JLabel Rules, Stats, Captures, DecArmy, NoRet, Turn, AttPerc, Rec, Round;
    private JLabel TotCap;
    private ImageIcon[] CapturedPieces;
    private JDesktopPane Game;
    private Controller contr;
    private JFrame GF = new JFrame(); //( GameFrame )
    private boolean PieceSelected, buttonpressed = false;
    private JButton SelectedButton;
    private String cardname;
    private int numofclicks=0;
    private EmptyTiles et = new EmptyTiles();
//    private enum STATE{
//        MENU,
//        GAME
//    };
//    private STATE state = STATE.MENU;

    /**
     * <b>constructor</b>: Creates a new Window and initializes some buttons  <br />
     * <b>postconditions</b>: A new window has benn created and new buttons have been initialized.
     * A new game starts.
     */
    public GraphicUI() {
        GF.setLayout(new GridLayout(8, 10));
        GF.setSize(1000, 1000);
        contr = new Controller();
        GF.setDefaultCloseOperation(EXIT_ON_CLOSE);
        init_game();
        GF.setVisible(true);
    }

    public ImageIcon scaleImage(ImageIcon icon, int w, int h) {
        int nw = icon.getIconWidth();
        int nh = icon.getIconHeight();

        if (icon.getIconWidth() > w) {
            nw = w;
            nh = (nw * icon.getIconHeight()) / icon.getIconWidth();
        }

        if (nh > h) {
            nh = h;
            nw = (icon.getIconWidth() * nh) / icon.getIconHeight();
        }

        return new ImageIcon(icon.getImage().getScaledInstance(nw, nh, Image.SCALE_DEFAULT));
    }

    public void init_game() {
        int counter = 0;
        buttons=new JButton[8][10];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 10; j++) {
                img = contr.getPlayer2().getArmy().getPArmy().get(counter).getHiddenimage();
                newimg = scaleImage(img, 100, 125);
                B = new JButton(newimg);
                B.setBackground(Color.white);
                B.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                B.setName(""+i+j);
                B.addActionListener(this);
                buttons[i][j]=B;
                GF.add(buttons[i][j]);
                //System.out.println(buttons[i][j].getName());
                counter++;
            }
        }
        counter = 0;
        for (int i = 3; i <= 4; i++) {
            for (int j = 0; j < 10; j++) {
                B=new JButton();
                B.setBackground(Color.white);
                B.setName(""+i+j);
                B.setForeground(Color.white);
                B.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                B.addActionListener(this);
                buttons[i][j]=B;
                GF.add(buttons[i][j]);
                //System.out.println(buttons[i][j].getName());
                counter++;
                if (et.ForbittenTiles(i, j)) {
                    buttons[i][j].setBackground(Color.getHSBColor(120, 30, 400));
                    buttons[i][j].setForeground(Color.getHSBColor(120, 30, 400));
                    buttons[i][j].setBorder(BorderFactory.createEmptyBorder());
                }
            }
        }
        counter=0;
        for (int i = 5; i < 8; i++) {
            for (int j = 0; j < 10; j++) {
                contr.getPlayer1().getArmy().getPArmy().get(counter).SetImage("Red");
                //System.out.println("Player2"+contr.getPlayer2());
                img = contr.getPlayer1().getArmy().getPArmy().get(counter).GetImage();
                newimg = scaleImage(img, 100, 125);
                B = new JButton(newimg);
                B.setBackground(Color.white);
                B.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                B.setName(""+i+j);
                B.addActionListener(this);
                buttons[i][j]=B;
                GF.add(buttons[i][j]);
                //System.out.println(buttons[i][j].getName());
                counter++;
            }
        }
    }

    public void hideButtons(){
        for (int i = 0;i < 8;i++){
            for (int j = 0;j < 10;j++){
                if(!contr.getBoard().getBoard()[i][j].getname().equals("EmptyTiles") && contr.getBoard().getBoard()[i][j].getColour().equals(contr.getTurn().getTurn().getName())){
                    buttons[i][j].setIcon(scaleImage(contr.getBoard().getBoard()[i][j].getHiddenimage(),100,125));
                }
                if(!contr.getBoard().getBoard()[i][j].getname().equals("EmptyTiles") && contr.getBoard().getBoard()[i][j].getColour().equals(contr.getTurn().getTurn().getOpponent().getName())){
                    buttons[i][j].setIcon(scaleImage(contr.getBoard().getBoard()[i][j].GetImage(),100,125));
                }
            }
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (!buttonpressed) {
//            buttonpressed = true;
            JButton button1 = (JButton) e.getSource();
            posX1 = Integer.parseInt(String.valueOf(button1.getName().charAt(0)));
            System.out.println("X button1 "+posX1);
            posY1 = Integer.parseInt(String.valueOf(button1.getName().charAt(1)));
            System.out.println("Y button1 "+posY2);
            System.out.println("Selected:" +contr.getBoard().getBoard()[posX1][posY1].getname());
            System.out.println(contr.getBoard().OutOfBounds(posX1,posY1));
            if(contr.getTurn().getTurn().getName()==contr.getBoard().getBoard()[posX1][posY1].getColour()) {
                System.out.println(contr.getTurn().getTurn().getName());
                if (!contr.getBoard().getBoard()[posX1][posY1].getname().equals("EmptyTiles") && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("Flag") && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("Trap")) {
                    buttonpressed = true;
                    if (contr.getBoard().OutOfBounds(posX1, posY1) == "NOT") {
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[0][0], contr.getBoard().PossibleMoves(posX1, posY1)[0][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[1][0], contr.getBoard().PossibleMoves(posX1, posY1)[1][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[2][0], contr.getBoard().PossibleMoves(posX1, posY1)[2][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[2][0]][contr.getBoard().PossibleMoves(posX1, posY1)[2][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[3][0], contr.getBoard().PossibleMoves(posX1, posY1)[3][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[3][0]][contr.getBoard().PossibleMoves(posX1, posY1)[3][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                    } else if (contr.getBoard().OutOfBounds(posX1, posY1) == "UP" || contr.getBoard().OutOfBounds(posX1, posY1) == "DOWN" || contr.getBoard().OutOfBounds(posX1, posY1) == "LEFT" || contr.getBoard().OutOfBounds(posX1, posY1) == "RIGHT") {
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[0][0], contr.getBoard().PossibleMoves(posX1, posY1)[0][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[1][0], contr.getBoard().PossibleMoves(posX1, posY1)[1][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[2][0], contr.getBoard().PossibleMoves(posX1, posY1)[2][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[2][0]][contr.getBoard().PossibleMoves(posX1, posY1)[2][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                    } else if (contr.getBoard().OutOfBounds(posX1, posY1) == "TOPRCORNER" || contr.getBoard().OutOfBounds(posX1, posY1) == "TOPLCORNER" || contr.getBoard().OutOfBounds(posX1, posY1) == "DOWNLCORNER" || contr.getBoard().OutOfBounds(posX1, posY1) == "DOWNRCORNER") {
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[0][0], contr.getBoard().PossibleMoves(posX1, posY1)[0][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                        if (!et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[1][0], contr.getBoard().PossibleMoves(posX1, posY1)[1][1])) {
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.blue, 5));
                        }
                    }
                }
            }
            } else {
            JButton button2 = (JButton) e.getSource();
            posX2 = Integer.parseInt(String.valueOf(button2.getName().charAt(0)));
            //System.out.println("X button2 "+posIb);
            posY2 = Integer.parseInt(String.valueOf(button2.getName().charAt(1)));
            //System.out.println("Y button2 "+posJb);
//            buttons[contr.getBoard().PossibleMoves(posX1,posY1)[0][0]][contr.getBoard().PossibleMoves(posX1,posY1)[0][1]].setBorder(BorderFactory.createEmptyBorder());
//            buttons[contr.getBoard().PossibleMoves(posX1,posY1)[1][0]][contr.getBoard().PossibleMoves(posX1,posY1)[1][1]].setBorder(BorderFactory.createEmptyBorder());
//            buttons[contr.getBoard().PossibleMoves(posX1,posY1)[2][0]][contr.getBoard().PossibleMoves(posX1,posY1)[2][1]].setBorder(BorderFactory.createEmptyBorder());
//            buttons[contr.getBoard().PossibleMoves(posX1,posY1)[3][0]][contr.getBoard().PossibleMoves(posX1,posY1)[3][1]].setBorder(BorderFactory.createEmptyBorder());
            if(contr.getBoard().OutOfBounds(posX1,posY1)=="NOT") {
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[2][0]][contr.getBoard().PossibleMoves(posX1, posY1)[2][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[3][0]][contr.getBoard().PossibleMoves(posX1, posY1)[3][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                for(int i=0;i<4;i++){
                    for(int j=0;j<1;j++){
                        if(et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[i][j],contr.getBoard().PossibleMoves(posX1, posY1)[i][j+1])){
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[i][j]][contr.getBoard().PossibleMoves(posX1, posY1)[i][j+1]].setBorder(BorderFactory.createEmptyBorder());
                        }
                    }
                }

            }else if (contr.getBoard().OutOfBounds(posX1,posY1)=="UP"||contr.getBoard().OutOfBounds(posX1,posY1)=="DOWN"||contr.getBoard().OutOfBounds(posX1,posY1)=="LEFT"||contr.getBoard().OutOfBounds(posX1,posY1)=="RIGHT"){
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[2][0]][contr.getBoard().PossibleMoves(posX1, posY1)[2][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                for(int i=0;i<3;i++){
                    for(int j=0;j<1;j++){
                        if(et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[i][j],contr.getBoard().PossibleMoves(posX1, posY1)[i][j+1])){
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[i][j]][contr.getBoard().PossibleMoves(posX1, posY1)[i][j+1]].setBorder(BorderFactory.createEmptyBorder());
                        }
                    }
                }
            }else if (contr.getBoard().OutOfBounds(posX1,posY1)=="TOPRCORNER"||contr.getBoard().OutOfBounds(posX1,posY1)=="TOPLCORNER"||contr.getBoard().OutOfBounds(posX1,posY1)=="DOWNLCORNER"||contr.getBoard().OutOfBounds(posX1,posY1)=="DOWNRCORNER"){
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                for(int i=0;i<2;i++){
                    for(int j=0;j<1;j++){
                        if(et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[i][j],contr.getBoard().PossibleMoves(posX1, posY1)[i][j+1])){
                            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[i][j]][contr.getBoard().PossibleMoves(posX1, posY1)[i][j+1]].setBorder(BorderFactory.createEmptyBorder());
                        }
                    }
                }
            }
            if(contr.getTurn().getTurn().getName()==contr.getBoard().getBoard()[posX1][posY1].getColour() && contr.getBoard().IsPossibleMove(posX1, posY1, posX2, posY2)) {
                if (!et.ForbittenTiles(posX2, posY2) && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("EmptyTiles") && contr.getBoard().IsPossibleMove(posX1, posY1, posX2, posY2) && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("Flag") && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("Trap")) {
                    SwitchButtons();
                    contr.getBoard().switchBoard(posX1, posY1, posX2, posY2);
                    if (contr.GreaterPow(contr.getBoard().getBoard()[posX1][posY1], contr.getBoard().getBoard()[posX2][posY2]) == 0){
                        if(contr.getTurn().getTurn().getName()==contr.getPlayer1().getName()) {
                            contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                            contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                        }else if(contr.getTurn().getTurn().getName()==contr.getPlayer2().getName()){
                            contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                            contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                        }
                        contr.getBoard().getBoard()[posX1][posY1]=new EmptyTiles();
                        contr.getBoard().getBoard()[posX2][posY2]=new EmptyTiles();
                        PrintList1();
                        DeleteButtons(posX1,posY1);
                        DeleteButtons(posX2,posY2);
                        System.out.println(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(0));
                        System.out.println("0");
                    } else if (contr.GreaterPow(contr.getBoard().getBoard()[posX1][posY1], contr.getBoard().getBoard()[posX2][posY2]) == 1) {
                        if(contr.getTurn().getTurn().getName()==contr.getPlayer1().getName()){
                            contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                        }else if(contr.getTurn().getTurn().getName()==contr.getPlayer2().getName()){
                            contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                        }
                        contr.getBoard().getBoard()[posX2][posY2]=new EmptyTiles();
                        PrintList1();
                        DeleteButtons(posX2,posY2);
                        System.out.println("1");
                    } else if (contr.GreaterPow(contr.getBoard().getBoard()[posX1][posY1], contr.getBoard().getBoard()[posX2][posY2]) == -1) {
                        System.out.println("-1");
                        if(contr.getTurn().getTurn().getName()==contr.getPlayer1().getName()){
                            contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                        }
                        else if(contr.getTurn().getTurn().getName()==contr.getPlayer2().getName()){
                            contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                        }
                        contr.getBoard().getBoard()[posX1][posY1]=new EmptyTiles();
                        DeleteButtons(posX1,posY1);
                        PrintList1();
                    }
                }
                hideButtons();
                contr.getTurn().changeTurn();
                buttonpressed = false;
            }

            System.out.println();
            //System.out.println("First "+buttons[posIa][posJa].getName()+" Second "+buttons[posIb][posJb].getName());
//            buttonpressed = false;

        }

    }

    public void SwitchButtons(){
        ImageIcon icon =(ImageIcon) buttons[posX1][posY1].getIcon();
        buttons[posX1][posY1].setIcon(buttons[posX2][posY2].getIcon());
        buttons[posX2][posY2].setIcon(icon);
    }

    public void DeleteButtons(int x,int y){
        buttons[x][y].setIcon(null);
    }

    public void PrintList1(){
        for(int i=0; i<contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size(); i++){
            System.out.println(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(i).getname());
        }
    }

}