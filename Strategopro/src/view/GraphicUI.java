package view;

import controller.Controller;
import model.army.Army;
import model.piece.BeastRider;

import javax.swing.*;
import java.awt.*;

/**
 * This class creates the jbuttons
 */
public class GraphicUI extends JFrame {

    private Image image;
    private JButton[] buttons;
    private JButton S1,S2;
    private Controller controller;
    private JLabel Rules, Stats, Captures, DecArmy, NoRet, Turn, AttPerc, Rec, Round;
    private JLabel TotCap;
    private ImageIcon [] CapturedPieces;
    private JDesktopPane Game;
    private JFrame GF = new JFrame(); //( GameFrame )
    private Army Red = new Army("Red");
    private Army Blue = new Army("Blue");
    /**
     * <b>constructor</b>: Creates a new Window and initializes some buttons  <br />
     * <b>postconditions</b>: A new window has benn created and new buttons have been initialized.
     * A new game starts.
     */
    public GraphicUI(){
        GF.setLayout(new GridLayout(8,10));
        GF.setSize(1000,1000);
//        BeastRider b2 = new BeastRider();
//        b2.SetImage("Red");
//        JButton b1 = new JButton(b2.GetImage());
//        GF.add(b1);
        init_game();





        GF.setVisible(true);

    }

    public void init_game(){
        buttons = new JButton[80];
        Red.setArmy();
        for(int i=0;i<30;i++){
                Red.getArmy().get(i).SetImage("Red");
                GF.add(buttons[i]=new JButton(Red.getArmy().get(i).GetImage()));
        }
        for(int i=30;i<50;i++){
           GF.add(buttons[i]=new JButton());
           if(i==32 || i==33 || i==36 || i==37 || i==42 || i==43 || i==46 || i==47){
               buttons[i].setBackground(Color.getHSBColor(120,30,400));
           }
        }
        Blue.setArmy();
        for(int i=50;i<80;i++){
            Blue.getArmy().get(i-50).SetImage("Blue");
            GF.add(buttons[i]=new JButton(Blue.getArmy().get(i-50).GetImage()));
        }

    }


}
