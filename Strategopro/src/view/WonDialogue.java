package view;

import javax.swing.*;

/**
 * This class creates a win dialogue.
 */
public class WonDialogue extends JFrame {
    WonDialogue(String hw){
        JFrame frame = new JFrame();
        frame.setSize(200,100);
        JTextField textFieldUserName = new JTextField();
        textFieldUserName.setText(hw);
        frame.add(textFieldUserName);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

}
