import javax.swing.*;

import model.Account;

public class Main extends JFrame{
    private JLabel question, option1, option2, option3, option4;
    private JButton send, back;
    private Account user;  


    public Main(){
        super("App ");
        setSize(1200, 700);
        setLocationRelativeTo(null); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }

    public static void main(String[] args) {
        new Main();
    }

}