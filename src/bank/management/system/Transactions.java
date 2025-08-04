

package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener {
    
    JButton deposit, withdraw, ministatement, pinchange, fastcash, balance, exit;
    String pinnumber;
    
    Transactions(String pinnumber){
        this.pinnumber = pinnumber;
          setLayout(null);
        
        ImageIcon il = new ImageIcon (ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = il.getImage().getScaledInstance(850, 800, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 800);
        add(image);
        
        JLabel text = new JLabel ("please select your Transaction");
        text.setBounds(210, 260, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
         deposit = new JButton ("Deposit");
        deposit.setBounds(150, 365, 150, 30);
        deposit.addActionListener(this);
        image.add(deposit);
        
         withdraw = new JButton ("Cash Withdrawl");
        withdraw.setBounds(335, 365, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
          fastcash = new JButton ("Fast Cash");
        fastcash.setBounds(150, 400, 150, 30);
        fastcash.addActionListener(this);
        image.add(fastcash);
        
         ministatement = new JButton (" Mini Statement");
        ministatement.setBounds(335, 400, 150, 30);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
         pinchange = new JButton ("Pin Change");
        pinchange.setBounds(150, 435, 150, 30);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balance = new JButton ("Balance Enquiry");
        balance.setBounds(335, 435, 150, 30);
        balance.addActionListener(this);
        image.add(balance);
        
            exit = new JButton ("Exit");
        exit.setBounds(335, 470, 150, 30);
        exit.addActionListener(this);
        image.add(exit);
        
        setSize(850,900);
        setLocation(300,0);
        setVisible(true);
        setUndecorated(true);
        
    }
public void actionPerformed(ActionEvent ae) {
    if (ae.getSource() == exit) {
        System.exit(0);
    }else if (ae.getSource() == deposit){
        setVisible(false);
        new Deposit(pinnumber).setVisible(true);
    } else if (ae.getSource() == withdraw) {
        setVisible(false);
        new Withdrawl(pinnumber).setVisible(true);
    }else if (ae.getSource() == fastcash){
        setVisible(false);
        new Fastcash(pinnumber).setVisible(true);
    }
}
    
    public static void main(String args[]) {
       
        new Transactions("");
    }
}
