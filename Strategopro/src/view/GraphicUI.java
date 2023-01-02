package view;

import com.sun.deploy.security.WIExplorerMyKeyStore;
import com.sun.xml.internal.bind.WhiteSpaceProcessor;
import controller.Controller;
import model.piece.EmptyTiles;
import javax.swing.*;
import javax.xml.stream.Location;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
    private JLabel text1 = new JLabel("ΕΝΕΡΓΟΙ ΚΑΝΟΝΕΣ");
    private JLabel text2 = new JLabel("ΣΤΑΤΙΣΤΙΚΑ");
    private JLabel text3 = new JLabel("ΑΙΧΜΑΛΩΤΙΣΕΙΣ");
    private ImageIcon[] CapturedPieces;
    private JDesktopPane Game;
    private Controller contr;
    private JFrame Frame = new JFrame();
    private JPanel GameBoard = new JPanel(); //( GameFrame )
    private JPanel BackGameBoard = new JPanel(new BorderLayout());
    private JPanel MENU = new JPanel();
    private JPanel FirstMPanel = new JPanel();
    private JLabel t1 = new JLabel("Μειωμένος Στρατός");
    private JLabel t2 = new JLabel("Καμία Υποχώριση");
    private Checkbox c1 = new Checkbox();
    private Checkbox c2 = new Checkbox();
    private JPanel SecondMPanel = new JPanel();
    private JLabel PlayerTurn = new JLabel();
    private JLabel PerSucAttacks = new JLabel("Ποσοστό Επιτ. Επίθεσης:");
    private JLabel t4 = new JLabel("Διασὠσεις:");
    private JLabel round = new JLabel("Γύρος: ");
    private JPanel ThirdMPanel = new JPanel();
    private JLabel t6 = new JLabel("Συνολικές Αιχμαλωτίσεις:");
    private boolean PieceSelected, buttonpressed = false;
    private JButton SelectedButton;
    private String cardname;
    private int numofclicks=0;
    private EmptyTiles et = new EmptyTiles();
    JPanel panel = new JPanel();
//    JLabel CapPiecesIm[][] = new JLabel[10];
    JLabel CapPiecesIm[][] = new JLabel[3][3];
    ImageIcon EmptyPos = new ImageIcon("src/resources/emptypos.png");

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
        CreateGameFrame();
    }

    private void CreateFirstPanel(){
        FirstMPanel.setPreferredSize(new Dimension(400, 75));
        FirstMPanel.setBackground(Color.white);
        t1.setFont(new Font("Arial", Font.PLAIN, 25));
        FirstMPanel.add(t1);
        FirstMPanel.add(c1);
        t2.setFont(new Font("Arial", Font.PLAIN, 25));
        FirstMPanel.add(t2);
        FirstMPanel.add(c2);
        FirstMPanel.setVisible(true);
        MENU.add(FirstMPanel);
    }

    private void CreateSecondPanel(){
        SecondMPanel.setPreferredSize(new Dimension(400, 200));
        SecondMPanel.setBackground(Color.white);
        if(contr.getTurn().getTurn().getName()=="Red") {
            PlayerTurn.setText("Player 1 turn");
            PlayerTurn.setFont(new Font("Arial", Font.PLAIN, 30));
        }
        SecondMPanel.add(PlayerTurn);
        PerSucAttacks.setPreferredSize(new Dimension(350, 50));
        PerSucAttacks.setFont(new Font("Arial", Font.PLAIN, 20));
        SecondMPanel.add(PerSucAttacks);
        t4.setPreferredSize(new Dimension(350, 52));
        t4.setFont(new Font("Arial", Font.PLAIN, 20));
        SecondMPanel.add(t4);
        round.setPreferredSize(new Dimension(350, 54));
        round.setFont(new Font("Arial", Font.PLAIN, 20));
        SecondMPanel.add(round);
        MENU.add(SecondMPanel);
    }

    private void CreateThirdPanel(){
        ImageIcon newimg = new ImageIcon();
        newimg=scaleImage(EmptyPos,100,125);
        ThirdMPanel.setPreferredSize(new Dimension(400, 450));
        ThirdMPanel.setLayout(new GridLayout(3,3));
        for(int i=0; i<3; i++){
            for(int j=0; j<3; j++){
                CapPiecesIm[i][j] = new JLabel();
                CapPiecesIm[i][j].setIcon(newimg);
                CapPiecesIm[i][j].setText("0");
                ThirdMPanel.add(CapPiecesIm[i][j]);
            }
        }
        panel.setPreferredSize(new Dimension(400, 200));
        panel.setBackground(Color.getHSBColor(120, 30, 400));
        ThirdMPanel.setBackground(Color.getHSBColor(120, 30, 400));
        t6.setFont(new Font("Arial", Font.PLAIN, 20));
        t6.setPreferredSize(new Dimension(350, 50));
        panel.add(t6);
        MENU.add(ThirdMPanel);
        MENU.add(panel);
    }

    private void CreateMenu(){
        MENU.setPreferredSize(new Dimension(400, 1000));
        MENU.setBackground(Color.getHSBColor(120, 30, 400));
        text1.setPreferredSize(new Dimension(300,50));
        text1.setFont(new Font("Arial", Font.PLAIN, 30));
        MENU.add(text1);
        CreateFirstPanel();
        text2.setPreferredSize(new Dimension(180,50));
        text2.setFont(new Font("Arial", Font.PLAIN, 30));
        MENU.add(text2);
        CreateSecondPanel();
        text3.setPreferredSize(new Dimension(230,50));
        text3.setFont(new Font("Arial", Font.PLAIN, 30));
        MENU.add(text3);
        CreateThirdPanel();
        MENU.setVisible(true);
    }

    private void CreateGame(){
        CreateGameBoard();
        BackGameBoard.setSize(1400,1000);
        BackGameBoard.setBackground(Color.red);
        CreateMenu();
        BackGameBoard.add(GameBoard, BorderLayout.WEST);
        BackGameBoard.add(MENU);
        BackGameBoard.setVisible(true);
    }

    private void CreateGameBoard(){
        GameBoard.setLayout(new GridLayout(8, 10));
        GameBoard.setSize(1000, 1000);
        contr = new Controller();
        init_game();
        GameBoard.setVisible(true);
    }

    private void CreateGameFrame(){
        CreateGame();
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.add(BackGameBoard);
        Frame.pack();
        Frame.setLocationRelativeTo(null);
        Frame.setResizable(false);
        Frame.setVisible(true);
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
                GameBoard.add(buttons[i][j]);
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
                GameBoard.add(buttons[i][j]);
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
                GameBoard.add(buttons[i][j]);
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
        round.setText("Γύρος: "+contr.getround());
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
            posY2 = Integer.parseInt(String.valueOf(button2.getName().charAt(1)));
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
                    Attack();
                }
                hideButtons();
                contr.getTurn().changeTurn();
                if(contr.getTurn().getTurn().getName().equals("Red")){
                    int counter=0;
                    ImageIcon newic;
//                    newblue=scaleImage(blue,100,125);
//                    newred=scaleImage(red,100,125);
                    PlayerTurn.setText("Player 1 turn");
                    System.out.println("Num of attacks Player 1 "+contr.getPlayer1().getNumofattacks());
                    System.out.println("Num of suc attacks Player 1 "+contr.getPlayer1().getSuccessattacks());
                    for(int i=0; i<3; i++){
                        for(int j=0; j<3; j++){
                            if(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size()>counter){
                                newic=scaleImage(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(counter).GetImage(),100,125);
                                CapPiecesIm[i][j].setIcon(newic);
                                CapPiecesIm[i][j].setText(String.valueOf(contr.getPlayer1().getMycapturedpieces().getNumofcaptpieces()[counter]));
                                counter++;
                            }
                            else{
                                ImageIcon newimg;
                                newimg=scaleImage(EmptyPos,100,125);
                                CapPiecesIm[i][j].setIcon(newimg);
                                CapPiecesIm[i][j].setText("0");
                            }
                        }
                    }
//                    counter=contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size();
//                    for(int i=0; i<3; i++){
//                        for(int j=0; j<3; j++){
//                            if(){
//                                newic=scaleImage(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(counter).GetImage(),100,125);
//                                CapPiecesIm[i][j].setIcon(newic);
//                                CapPiecesIm[i][j].setText(String.valueOf(contr.getPlayer1().getMycapturedpieces().getNumofcaptpieces()[counter]));
//                                counter++;
//                            }
//                        }

//                    for(int i=0; i<3; i++) {
//                        for (int j = 0; j < 3; j++) {
////                            contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(counter).GetImage();
//                            if(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size()!=0 && counter<contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size()) {
//                                newic=scaleImage(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(counter).GetImage(),100,125);
//                                CapPiecesIm[i][j].setIcon(newic);
//                                CapPiecesIm[i][j].setText("1");
//                                counter++;
//                            }
//                        }
//                    }
//                    if(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size()!=0){
//                        CapPiecesIm[i]
//                    }
                    counter=0;
                    if(contr.getPlayer1().getNumofattacks()!=0){
                        PerSucAttacks.setText("Ποσοστό Επιτ. Επίθεσης: "+(contr.getPlayer1().getSuccessattacks()*100)/contr.getPlayer1().getNumofattacks());
                    }
                    contr.getPlayer1().Played();
                }
                else{
                    int counter=0;
                    ImageIcon newic;
                    PlayerTurn.setText("Player 2 turn");
                    System.out.println("Num of attacks Player 2 "+contr.getPlayer2().getNumofattacks());
                    System.out.println("Num of suc attacks Player2 "+contr.getPlayer2().getSuccessattacks());
                    for(int i=0; i<3; i++){
                        for(int j=0; j<3; j++){
                            if(contr.getPlayer2().getMycapturedpieces().getCapturedPieces().size()>counter){
                                newic=scaleImage(contr.getPlayer2().getMycapturedpieces().getCapturedPieces().get(counter).GetImage(),100,125);
                                CapPiecesIm[i][j].setIcon(newic);
                                CapPiecesIm[i][j].setText(String.valueOf(contr.getPlayer2().getMycapturedpieces().getNumofcaptpieces()[counter]));
                                counter++;
                            }
                            else{
                                ImageIcon newimg;
                                newimg=scaleImage(EmptyPos,100,125);
                                CapPiecesIm[i][j].setIcon(newimg);
                                CapPiecesIm[i][j].setText("0");
                            }
                        }
                    }
                    if(contr.getPlayer2().getNumofattacks()!=0){
                        PerSucAttacks.setText("Ποσοστό Επιτ. Επίθεσης: "+(contr.getPlayer2().getSuccessattacks()*100)/contr.getPlayer2().getNumofattacks());
                    }
                    contr.getPlayer2().Played();
                }
                buttonpressed = false;
            }
        }
        if(contr.getPlayer1().hasPlayed() && contr.getPlayer2().hasPlayed()) {
            round.setText("Γύρος: " + contr.IncreaseRound());
            contr.getPlayer1().HasNotPlayed();
            contr.getPlayer2().HasNotPlayed();
        }
    }

    public void SwitchButtons(){
        ImageIcon icon = (ImageIcon) buttons[posX1][posY1].getIcon();
        buttons[posX1][posY1].setIcon(buttons[posX2][posY2].getIcon());
        buttons[posX2][posY2].setIcon(icon);
    }

    public void DeleteButtons(int x,int y){
        buttons[x][y].setIcon(null);
    }

    public void Attack() {
        if (contr.getBoard().getBoard()[posX1][posY1].getColour() != contr.getBoard().getBoard()[posX2][posY2].getColour() && contr.getBoard().getBoard()[posX2][posY2].getColour() != contr.getBoard().getBoard()[posX1][posY1].getColour()) {
            if (!contr.getBoard().getBoard()[posX1][posY1].getname().equals("EmptyTiles") && !contr.getBoard().getBoard()[posX2][posY2].getname().equals("EmptyTiles")) {
                if (contr.GreaterPow(contr.getBoard().getBoard()[posX1][posY1], contr.getBoard().getBoard()[posX2][posY2]) == 0) {
                    if (contr.getTurn().getTurn().getName() == contr.getPlayer1().getName()) {
                        System.out.println(contr.getTurn().getTurn().getName());
//                        contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
//                        contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer1().IncreaseNumOfAttacks();
                    } else if (contr.getTurn().getTurn().getName() == contr.getPlayer2().getName()) {
                        System.out.println(contr.getTurn().getTurn().getName());
//                        contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
//                        contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().IncreaseNumOfAttacks();
                    }
                    contr.getBoard().getBoard()[posX1][posY1] = et;
                    contr.getBoard().getBoard()[posX2][posY2] = et;
                    PrintList1();
                    PrintList2();
                    DeleteButtons(posX1, posY1);
                    DeleteButtons(posX2, posY2);
                    System.out.println("This is case 0");
                } else if (contr.GreaterPow(contr.getBoard().getBoard()[posX2][posY2], contr.getBoard().getBoard()[posX1][posY1]) == 1) {
                    System.out.println("This is current Player: "+contr.getBoard().getBoard()[posX1][posY1].getPower());
                    System.out.println("This is op Player: "+contr.getBoard().getBoard()[posX2][posY2].getPower());
                    if (contr.getTurn().getTurn().getName() == contr.getPlayer1().getName()) {
                        System.out.println(contr.getTurn().getTurn().getName());
//                        contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer1().IncreaseNumOfAttacks();
                        contr.getPlayer1().IncreaseNumOfSuccessfulAtt();
                    } else if (contr.getTurn().getTurn().getName() == contr.getPlayer2().getName()) {
                        System.out.println(contr.getTurn().getTurn().getName());
//                        contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().IncreaseNumOfAttacks();
                        contr.getPlayer2().IncreaseNumOfSuccessfulAtt();
                    }
                    contr.getBoard().getBoard()[posX1][posY1] = et;
                    PrintList1();
                    PrintList2();
                    DeleteButtons(posX1, posY1);
                    System.out.println("This is case 1");
                } else if (contr.GreaterPow(contr.getBoard().getBoard()[posX2][posY2], contr.getBoard().getBoard()[posX1][posY1]) == -1) {
                    System.out.println("This is current Player: "+contr.getBoard().getBoard()[posX2][posY2]);
                    System.out.println("This is op Player: "+contr.getBoard().getBoard()[posX1][posY1]);
                    if (contr.getTurn().getTurn().getName() == contr.getPlayer1().getName()) {
                        System.out.println(contr.getTurn().getTurn().getName());
                        System.out.println(contr.getPlayer1().getName());
//                        contr.getPlayer2().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer1().IncreaseNumOfAttacks();
                    } else if (contr.getTurn().getTurn().getName() == contr.getPlayer2().getName()) {
                        System.out.println(contr.getTurn().getTurn().getName());
//                        contr.getPlayer1().getMycapturedpieces().getCapturedPieces().add(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer2().IncreaseNumOfAttacks();
                    }
                    contr.getBoard().getBoard()[posX2][posY2] = et;
                    DeleteButtons(posX2, posY2);
                    PrintList1();
                    PrintList2();
                    System.out.println("This is case -1");
                }
            }
        }
    }

    public void PrintList1(){
        System.out.println("This is players 1 list");
        for(int i=0; i<contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size(); i++){
            System.out.println(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(i).getname());
        }
    }

    public void PrintList2(){
        System.out.println("This is players 2 list");
        for(int i=0; i<contr.getPlayer2().getMycapturedpieces().getCapturedPieces().size(); i++){
            System.out.println(contr.getPlayer2().getMycapturedpieces().getCapturedPieces().get(i).getname());
        }
    }

//    public String[] SamePieces(){
//        String[] SameP =new String[11];
//        SameP[0]=("Dragon");
//        SameP[1]=("Mage");
//        SameP[2]=("Knight");
//        SameP[3]=("BeastRider");
//        SameP[4]=("Sorceress");
//        SameP[5]=("LavaBeast");
//        SameP[6]=("Yeti");
//        SameP[7]=("Elf");
//        SameP[8]=("Dwarf");
//        SameP[9]=("Scout");
//        SameP[10]=("Slayer");
//        return SameP;
//    }

}
