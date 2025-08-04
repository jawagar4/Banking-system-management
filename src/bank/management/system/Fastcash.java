

package bank.management.system;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class Fastcash extends JFrame implements ActionListener {
    
    JButton deposit, withdraw, ministatement, pinchange, fastcash, balance, exit;
    String pinnumber;
    
    Fastcash(String pinnumber){
        this.pinnumber = pinnumber;
          setLayout(null);
        
        ImageIcon il = new ImageIcon (ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = il.getImage().getScaledInstance(850, 800, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 850, 800);
        add(image);
        
        JLabel text = new JLabel ("Select Withdrawl Amount");
        text.setBounds(210, 260, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
         deposit = new JButton ("Rs 200");
        deposit.setBounds(150, 365, 150, 30);
        deposit.addActionListener(this);
        image.add(deposit);
        
         withdraw = new JButton ("Rs 500");
        withdraw.setBounds(335, 365, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);
        
          fastcash = new JButton ("Rs 1000");
        fastcash.setBounds(150, 400, 150, 30);
        fastcash.addActionListener(this);
        image.add(fastcash);
        
         ministatement = new JButton (" Rs 2000");
        ministatement.setBounds(335, 400, 150, 30);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
         pinchange = new JButton ("Rs 5000");
        pinchange.setBounds(150, 435, 150, 30);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balance = new JButton ("Rs 10000");
        balance.setBounds(335, 435, 150, 30);
        balance.addActionListener(this);
        image.add(balance);
        
            exit = new JButton ("Back");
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
       setVisible(false);
       new Transactions (pinnumber).setVisible(true);
    }else {
        String amount = ((JButton)ae.getSource()).getText().substring(3);
        Conn c =new Conn();
        try{
            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            int balance = 0;
            while(rs.next()){
                if (rs.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                }else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
            if(ae.getSource() != exit && balance < Integer.parseInt(amount)){
                JOptionPane.showMessageDialog(null, "Insufficient Balance");
                return;
            }
            Date date = new Date();
            String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'withdrawl', '"+amount+"')";
            c.s.executeUpdate(query);
            JOptionPane.showMessageDialog(null, "Rs"+amount+ "Debited sucessfully");
            
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
            
        }catch(Exception e){
            System.out.println(e);
        }
    } 
        
    }
    
    public static void main(String args[]) {
       
        new Fastcash("");
    }
}
