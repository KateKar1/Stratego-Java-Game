package view;

import controller.Controller;
import model.piece.EmptyTiles;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class creates the game frame.
 */
public class GraphicUI extends JFrame implements ActionListener {

    private ImageIcon img, newimg;
    private JButton B;
    private int posX1, posY1, posX2, posY2;
    private JButton[][] buttons;
    private JLabel text1 = new JLabel("ΕΝΕΡΓΟΙ ΚΑΝΟΝΕΣ");
    private JLabel text2 = new JLabel("ΣΤΑΤΙΣΤΙΚΑ");
    private JLabel text3 = new JLabel("ΑΙΧΜΑΛΩΤΙΣΕΙΣ");
    private Controller contr;
    private JFrame Frame = new JFrame();
    private JPanel GameBoard = new JPanel();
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
    private boolean buttonpressed = false;
    private EmptyTiles et = new EmptyTiles();
    private JPanel panel = new JPanel();
    private JLabel CapPiecesIm[][] = new JLabel[3][3];
    private ImageIcon EmptyPos = new ImageIcon("src/resources/emptypos.png");
    private JFrame StartingMenu = new JFrame();
    private JPanel SM = new JPanel();
    private JLabel STRA = new JLabel("STRA");
    private JLabel TEGO = new JLabel("TEGO");
    private JButton Play = new JButton("PLAY");
    private JButton Exit = new JButton("EXIT");

    /**
     * <b>constructor</b>: Creates a new Window and initializes some buttons  <br />
     * <b>postconditions</b>: A new window has been created and new buttons have been initialized.
     * A new game starts.
     */
    public GraphicUI() {
        StartingFrame();
    }

    /**
     * The first panel on the menu panel.
     */

    private void CreateFirstPanel() {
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

    /**
     * The second panel on the menu panel.
     */

    private void CreateSecondPanel() {
        SecondMPanel.setPreferredSize(new Dimension(400, 200));
        SecondMPanel.setBackground(Color.white);
        if (contr.getTurn().getTurn().getName() == "Red") {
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

    /**
     * The third panel on the menu panel that has grid layout in order to represent the captured pieces of each player.
     */

    private void CreateThirdPanel() {
        ImageIcon newimg = new ImageIcon();
        newimg = scaleImage(EmptyPos, 100, 125);
        ThirdMPanel.setPreferredSize(new Dimension(400, 450));
        ThirdMPanel.setLayout(new GridLayout(3, 3));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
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

    /**
     * This method creates the menu panel that the first second and third panel are attached onto.
     */

    private void CreateMenu() {
        MENU.setPreferredSize(new Dimension(400, 1000));
        MENU.setBackground(Color.getHSBColor(120, 30, 400));
        text1.setPreferredSize(new Dimension(300, 50));
        text1.setFont(new Font("Arial", Font.PLAIN, 30));
        MENU.add(text1);
        CreateFirstPanel();
        text2.setPreferredSize(new Dimension(180, 50));
        text2.setFont(new Font("Arial", Font.PLAIN, 30));
        MENU.add(text2);
        CreateSecondPanel();
        text3.setPreferredSize(new Dimension(230, 50));
        text3.setFont(new Font("Arial", Font.PLAIN, 30));
        MENU.add(text3);
        CreateThirdPanel();
        MENU.setVisible(true);
    }

    /**
     * (main panel)
     * This method creates the panel that hosts all the panels.
     */

    private void CreateGame() {
        CreateGameBoard();
        BackGameBoard.setSize(1400, 1000);
        BackGameBoard.setBackground(Color.red);
        CreateMenu();
        BackGameBoard.add(GameBoard, BorderLayout.WEST);
        BackGameBoard.add(MENU);
        BackGameBoard.setVisible(true);
    }

    /**
     * Creates the game board and initializes the buttons.
     */

    private void CreateGameBoard() {
        GameBoard.setLayout(new GridLayout(8, 10));
        GameBoard.setSize(1000, 1000);
        contr = new Controller();
        init_game();
        GameBoard.setVisible(true);
    }

    /**
     * This method creates the frame that hosts all the above.
     */

    private void CreateGameFrame() {
        CreateGame();
        Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Frame.add(BackGameBoard);
        Frame.pack();
        Frame.setLocationRelativeTo(null);
        Frame.setResizable(false);
        Frame.setVisible(true);
    }

    /**
     * Creates the starting frame with a Play and an Exit button.
     */

    private void StartingFrame() {
        StartingMenu.setSize(600, 400);
        StartingMenu.setLocationRelativeTo(null);
        StartingMenu.setResizable(false);
        SM.setBackground(Color.getHSBColor(120, 30, 400));
        STRA.setFont(new Font("Arial", Font.PLAIN, 80));
        STRA.setForeground(Color.red);
        SM.add(STRA);
        TEGO.setFont(new Font("Arial", Font.PLAIN, 80));
        TEGO.setForeground(Color.blue);
        SM.add(TEGO);
        Play.setPreferredSize(new Dimension(400, 75));
        Play.setBackground(Color.white);
        Play.setFont(new Font("Arial", Font.PLAIN, 40));
        Play.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 10));
        Exit.setPreferredSize(new Dimension(400, 75));
        Exit.setBackground(Color.white);
        Exit.setBorder(BorderFactory.createLineBorder(Color.ORANGE, 10));
        Exit.setFont(new Font("Arial", Font.PLAIN, 40));
        SM.add(Play);
        Exit.setLocation(400, 200);
        SM.add(Exit);
        StartingMenu.add(SM);
        StartingMenu.setVisible(true);
        Play.addActionListener(e -> {
            CreateGameFrame();
            StartingMenu.setVisible(false);
        });
        Exit.addActionListener(e -> StartingMenu.dispose());
    }


    /**
     * This method scales the images of the pieces in order to fit onto the Jbuttons.
     *
     * @param icon
     * @param w
     * @param h
     * @return the scaled image.
     */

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

    /**
     * This method initializes the game board.
     * It creates 80 JButtons and assigns images on them, also it gives them names according to their coordinates and adds the action listener on each button.
     */

    public void init_game() {
        int counter = 0;
        buttons = new JButton[8][10];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 10; j++) {
                img = contr.getPlayer2().getArmy().getPArmy().get(counter).getHiddenimage();
                newimg = scaleImage(img, 100, 125);
                B = new JButton(newimg);
                B.setBackground(Color.white);
                B.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                B.setName("" + i + j);
                B.addActionListener(this);
                buttons[i][j] = B;
                GameBoard.add(buttons[i][j]);
                counter++;
            }
        }
        counter = 0;
        for (int i = 3; i <= 4; i++) {
            for (int j = 0; j < 10; j++) {
                B = new JButton();
                B.setBackground(Color.white);
                B.setName("" + i + j);
                B.setForeground(Color.white);
                B.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                B.addActionListener(this);
                buttons[i][j] = B;
                GameBoard.add(buttons[i][j]);
                counter++;
                if (et.ForbittenTiles(i, j)) {
                    buttons[i][j].setBackground(Color.getHSBColor(120, 30, 400));
                    buttons[i][j].setForeground(Color.getHSBColor(120, 30, 400));
                    buttons[i][j].setBorder(BorderFactory.createEmptyBorder());
                }
            }
        }
        counter = 0;
        for (int i = 5; i < 8; i++) {
            for (int j = 0; j < 10; j++) {
                contr.getPlayer1().getArmy().getPArmy().get(counter).SetImage("Red");
                img = contr.getPlayer1().getArmy().getPArmy().get(counter).GetImage();
                newimg = scaleImage(img, 100, 125);
                B = new JButton(newimg);
                B.setBackground(Color.white);
                B.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
                B.setName("" + i + j);
                B.addActionListener(this);
                buttons[i][j] = B;
                GameBoard.add(buttons[i][j]);
                counter++;
            }
        }
    }

    /**
     * This method is used when we want to hide the army of a player, when it's not his turn.
     */

    public void hideButtons() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 10; j++) {
                if (!contr.getBoard().getBoard()[i][j].getname().equals("EmptyTiles") && contr.getBoard().getBoard()[i][j].getColour().equals(contr.getTurn().getTurn().getName())) {
                    buttons[i][j].setIcon(scaleImage(contr.getBoard().getBoard()[i][j].getHiddenimage(), 100, 125));
                }
                if (!contr.getBoard().getBoard()[i][j].getname().equals("EmptyTiles") && contr.getBoard().getBoard()[i][j].getColour().equals(contr.getTurn().getTurn().getOpponent().getName())) {
                    buttons[i][j].setIcon(scaleImage(contr.getBoard().getBoard()[i][j].GetImage(), 100, 125));
                }
            }
        }
    }

    /**
     * This method includes all the action events.
     * It allows us to move the buttons to the correct positions, to attack the opponent ands to capture pieces.
     * Also it implements all the special abilities of the special movable pieces.
     *
     * @param e
     */

    @Override
    public void actionPerformed(ActionEvent e) {
        round.setText("Γύρος: " + contr.getround());
        if (!buttonpressed) {
            JButton button1 = (JButton) e.getSource();
            posX1 = Integer.parseInt(String.valueOf(button1.getName().charAt(0)));
            posY1 = Integer.parseInt(String.valueOf(button1.getName().charAt(1)));
            if (contr.getTurn().getTurn().getName() == contr.getBoard().getBoard()[posX1][posY1].getColour()) {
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

            if (contr.getTurn().getTurn().getName() == contr.getBoard().getBoard()[posX1][posY1].getColour() && contr.getTurn().getTurn().getName() != contr.getBoard().getBoard()[posX2][posY2].getColour() && contr.getBoard().IsPossibleMove(posX1, posY1, posX2, posY2)) {
                deselectTiles();
                if (!et.ForbittenTiles(posX2, posY2) && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("EmptyTiles") && contr.getBoard().IsPossibleMove(posX1, posY1, posX2, posY2) && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("Flag") && !contr.getBoard().getBoard()[posX1][posY1].getname().equals("Trap")) {
                    if (contr.getBoard().getBoard()[posX2][posY2].getname().equals("Trap")) {
                        if (!contr.getBoard().getBoard()[posX1][posY1].getname().equals("Dwarf")) {
                            contr.getBoard().getBoard()[posX1][posY1] = new EmptyTiles();
                            contr.getBoard().getBoard()[posX2][posY2] = new EmptyTiles();
                            buttons[posX1][posY1].setIcon(null);
                            buttons[posX2][posY2].setIcon(null);
                            if (contr.getTurn().getTurn().getName().equals("Red")) {
                                contr.getPlayer1().IncreaseNumOfAttacks();
                            } else {
                                contr.getPlayer2().IncreaseNumOfAttacks();
                            }
                        } else {
                            SwitchButtons();
                            contr.getBoard().switchBoard(posX1, posY1, posX2, posY2);
                            contr.getBoard().getBoard()[posX1][posY1] = new EmptyTiles();
                            buttons[posX1][posY1].setIcon(null);
                            if (contr.getTurn().getTurn().getName().equals("Red")) {
                                contr.getPlayer1().IncreaseNumOfAttacks();
                                contr.getPlayer1().IncreaseNumOfSuccessfulAtt();
                            } else {
                                contr.getPlayer2().IncreaseNumOfAttacks();
                                contr.getPlayer2().IncreaseNumOfSuccessfulAtt();
                            }
                        }
                    } else if (contr.getBoard().getBoard()[posX2][posY2].getname().equals("Flag")) {
                        if (contr.getTurn().getTurn().getName().equals("Red")) {
                            contr.getPlayer1().setHasCapturedFlag();

                        } else {
                            contr.getPlayer2().setHasCapturedFlag();
                        }
                        SwitchButtons();
                        contr.getBoard().switchBoard(posX1, posY1, posX2, posY2);
                        contr.getBoard().getBoard()[posX1][posY1] = new EmptyTiles();
                        buttons[posX1][posY1].setIcon(null);
                    } else if (contr.getBoard().getBoard()[posX2][posY2].getname().equals("Dragon") && contr.getBoard().getBoard()[posX1][posY1].getname().equals("Slayer")) {
                        SwitchButtons();
                        contr.getBoard().switchBoard(posX1, posY1, posX2, posY2);
                        contr.getBoard().getBoard()[posX1][posY1] = new EmptyTiles();
                        buttons[posX1][posY1].setIcon(null);
                        if (contr.getTurn().getTurn().getName().equals("Red")) {
                            contr.getPlayer1().IncreaseNumOfAttacks();
                            contr.getPlayer1().IncreaseNumOfSuccessfulAtt();
                        } else {
                            contr.getPlayer2().IncreaseNumOfAttacks();
                            contr.getPlayer2().IncreaseNumOfSuccessfulAtt();
                        }
                    } else {
                        SwitchButtons();
                        contr.getBoard().switchBoard(posX1, posY1, posX2, posY2);
                        Attack();
                    }
                }
                hideButtons();
                contr.getTurn().changeTurn();
                if (contr.getTurn().getTurn().getName().equals("Red")) {
                    int counter = 0;
                    ImageIcon newic;
                    PlayerTurn.setText("Player 1 turn");
                    t6.setText("Συνολικές Αιχμαλωτήσεις:" + contr.getPlayer1().getCaptures());
                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            if (contr.getPlayer1().getMycapturedpieces().getCapturedPieces().size() > counter) {
                                newic = scaleImage(contr.getPlayer1().getMycapturedpieces().getCapturedPieces().get(counter).GetImage(), 100, 125);
                                CapPiecesIm[i][j].setIcon(newic);
                                CapPiecesIm[i][j].setText(String.valueOf(contr.getPlayer1().getMycapturedpieces().getNumofcaptpieces()[counter]));
                                counter++;
                            } else {
                                ImageIcon newimg;
                                newimg = scaleImage(EmptyPos, 100, 125);
                                CapPiecesIm[i][j].setIcon(newimg);
                                CapPiecesIm[i][j].setText("0");
                            }
                        }
                    }
                    counter = 0;
                    if (contr.getPlayer1().getNumofattacks() != 0) {
                        PerSucAttacks.setText("Ποσοστό Επιτ. Επίθεσης: " + (contr.getPlayer1().getSuccessattacks() * 100) / contr.getPlayer1().getNumofattacks());
                    }
                    contr.getPlayer1().Played();
                } else {
                    int counter = 0;
                    ImageIcon newic;
                    PlayerTurn.setText("Player 2 turn");
                    t6.setText("Συνολικές Αιχμαλωτήσεις:" + contr.getPlayer2().getCaptures());
                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            if (contr.getPlayer2().getMycapturedpieces().getCapturedPieces().size() > counter) {
                                newic = scaleImage(contr.getPlayer2().getMycapturedpieces().getCapturedPieces().get(counter).GetImage(), 100, 125);
                                CapPiecesIm[i][j].setIcon(newic);
                                CapPiecesIm[i][j].setText(String.valueOf(contr.getPlayer2().getMycapturedpieces().getNumofcaptpieces()[counter]));
                                counter++;
                            } else {
                                ImageIcon newimg;
                                newimg = scaleImage(EmptyPos, 100, 125);
                                CapPiecesIm[i][j].setIcon(newimg);
                                CapPiecesIm[i][j].setText("0");
                            }
                        }
                    }
                    if (contr.getPlayer2().getNumofattacks() != 0) {
                        PerSucAttacks.setText("Ποσοστό Επιτ. Επίθεσης: " + (contr.getPlayer2().getSuccessattacks() * 100) / contr.getPlayer2().getNumofattacks());
                    }
                    contr.getPlayer2().Played();
                }
                checkIfWon();
                buttonpressed = false;
            } else {
                deselectTiles();
                buttonpressed = false;
            }
        }
        if (contr.getPlayer1().hasPlayed() && contr.getPlayer2().hasPlayed()) {
            round.setText("Γύρος: " + contr.IncreaseRound());
            contr.getPlayer1().HasNotPlayed();
            contr.getPlayer2().HasNotPlayed();
        }
    }

    /**
     * This method switches the icons of the JButtons, in order for the pieces to switch positions.
     */

    public void SwitchButtons() {
        ImageIcon icon = (ImageIcon) buttons[posX1][posY1].getIcon();
        buttons[posX1][posY1].setIcon(buttons[posX2][posY2].getIcon());
        buttons[posX2][posY2].setIcon(icon);
    }

    /**
     * This method deletes the buttons.
     * When a piece is captured it must be deleted from the game board.
     *
     * @param x coordinate
     * @param y coordinate
     */

    public void DeleteButtons(int x, int y) {
        buttons[x][y].setIcon(null);
    }

    /**
     * This method deletes the borders of the JButtons.
     */
    public void deselectTiles() {
        if (contr.getBoard().OutOfBounds(posX1, posY1) == "NOT") {
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[2][0]][contr.getBoard().PossibleMoves(posX1, posY1)[2][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[3][0]][contr.getBoard().PossibleMoves(posX1, posY1)[3][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 1; j++) {
                    if (et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[i][j], contr.getBoard().PossibleMoves(posX1, posY1)[i][j + 1])) {
                        buttons[contr.getBoard().PossibleMoves(posX1, posY1)[i][j]][contr.getBoard().PossibleMoves(posX1, posY1)[i][j + 1]].setBorder(BorderFactory.createEmptyBorder());
                    }
                }
            }

        } else if (contr.getBoard().OutOfBounds(posX1, posY1) == "UP" || contr.getBoard().OutOfBounds(posX1, posY1) == "DOWN" || contr.getBoard().OutOfBounds(posX1, posY1) == "LEFT" || contr.getBoard().OutOfBounds(posX1, posY1) == "RIGHT") {
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[2][0]][contr.getBoard().PossibleMoves(posX1, posY1)[2][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 1; j++) {
                    if (et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[i][j], contr.getBoard().PossibleMoves(posX1, posY1)[i][j + 1])) {
                        buttons[contr.getBoard().PossibleMoves(posX1, posY1)[i][j]][contr.getBoard().PossibleMoves(posX1, posY1)[i][j + 1]].setBorder(BorderFactory.createEmptyBorder());
                    }
                }
            }
        } else if (contr.getBoard().OutOfBounds(posX1, posY1) == "TOPRCORNER" || contr.getBoard().OutOfBounds(posX1, posY1) == "TOPLCORNER" || contr.getBoard().OutOfBounds(posX1, posY1) == "DOWNLCORNER" || contr.getBoard().OutOfBounds(posX1, posY1) == "DOWNRCORNER") {
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[0][0]][contr.getBoard().PossibleMoves(posX1, posY1)[0][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            buttons[contr.getBoard().PossibleMoves(posX1, posY1)[1][0]][contr.getBoard().PossibleMoves(posX1, posY1)[1][1]].setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY));
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 1; j++) {
                    if (et.ForbittenTiles(contr.getBoard().PossibleMoves(posX1, posY1)[i][j], contr.getBoard().PossibleMoves(posX1, posY1)[i][j + 1])) {
                        buttons[contr.getBoard().PossibleMoves(posX1, posY1)[i][j]][contr.getBoard().PossibleMoves(posX1, posY1)[i][j + 1]].setBorder(BorderFactory.createEmptyBorder());
                    }
                }
            }
        }
    }

    /**
     * This method makes the attack using the greaterpow method and puts the captured pieces in the corresponding lists.
     */
    public void Attack() {
        if (contr.getBoard().getBoard()[posX1][posY1].getColour() != contr.getBoard().getBoard()[posX2][posY2].getColour() && contr.getBoard().getBoard()[posX2][posY2].getColour() != contr.getBoard().getBoard()[posX1][posY1].getColour()) {
            if (!contr.getBoard().getBoard()[posX1][posY1].getname().equals("EmptyTiles") && !contr.getBoard().getBoard()[posX2][posY2].getname().equals("EmptyTiles")) {
                if (contr.GreaterPow(contr.getBoard().getBoard()[posX1][posY1], contr.getBoard().getBoard()[posX2][posY2]) == 0) {
                    if (contr.getTurn().getTurn().getName() == contr.getPlayer1().getName()) {
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer1().IncreaseNumOfAttacks();
                        contr.getPlayer1().IncreaseNumOfCaptures();
                        contr.getPlayer2().IncreaseNumOfCaptures();
                    } else if (contr.getTurn().getTurn().getName() == contr.getPlayer2().getName()) {
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().IncreaseNumOfAttacks();
                        contr.getPlayer2().IncreaseNumOfCaptures();
                        contr.getPlayer1().IncreaseNumOfCaptures();
                    }
                    contr.getBoard().getBoard()[posX1][posY1] = et;
                    contr.getBoard().getBoard()[posX2][posY2] = et;
                    DeleteButtons(posX1, posY1);
                    DeleteButtons(posX2, posY2);
                } else if (contr.GreaterPow(contr.getBoard().getBoard()[posX2][posY2], contr.getBoard().getBoard()[posX1][posY1]) == 1) {
                    if (contr.getTurn().getTurn().getName() == contr.getPlayer1().getName()) {
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer1().IncreaseNumOfAttacks();
                        contr.getPlayer1().IncreaseNumOfSuccessfulAtt();
                        contr.getPlayer1().IncreaseNumOfCaptures();
                    } else if (contr.getTurn().getTurn().getName() == contr.getPlayer2().getName()) {
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX1][posY1]);
                        contr.getPlayer2().IncreaseNumOfAttacks();
                        contr.getPlayer2().IncreaseNumOfSuccessfulAtt();
                        contr.getPlayer2().IncreaseNumOfCaptures();
                    }
                    contr.getBoard().getBoard()[posX1][posY1] = et;
                    DeleteButtons(posX1, posY1);
                } else if (contr.GreaterPow(contr.getBoard().getBoard()[posX2][posY2], contr.getBoard().getBoard()[posX1][posY1]) == -1) {
                    if (contr.getTurn().getTurn().getName() == contr.getPlayer1().getName()) {
                        contr.getPlayer2().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer1().IncreaseNumOfAttacks();
                        contr.getPlayer2().IncreaseNumOfCaptures();
                    } else if (contr.getTurn().getTurn().getName() == contr.getPlayer2().getName()) {
                        contr.getPlayer1().getMycapturedpieces().insert(contr.getBoard().getBoard()[posX2][posY2]);
                        contr.getPlayer2().IncreaseNumOfAttacks();
                        contr.getPlayer1().IncreaseNumOfCaptures();
                    }
                    contr.getBoard().getBoard()[posX2][posY2] = et;
                    SwitchButtons();
                    contr.getBoard().switchBoard(posX1, posY1, posX2, posY2);
                    DeleteButtons(posX1, posY1);
                }
            }
        }
    }

    /**
     * A dialogue window pops if one of the two player's have captured the flag.
     */

    public void checkIfWon() {
        if (contr.getPlayer1().getHasCapturedFlag()) {
            WonDialogue w = new WonDialogue("Player 1 has won!");
        } else if (contr.getPlayer2().getHasCapturedFlag()) {
            WonDialogue w = new WonDialogue("Player 2 has won!");
        }
    }
}
