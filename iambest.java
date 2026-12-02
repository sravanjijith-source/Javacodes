import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class login extends JFrame implements ActionListener{
    JLabel l1,l2,status;
    JTextField f1;
    JPasswordField f2;
    JButton b;
    login(){
    setSize(300,200);
    
    setLayout(new FlowLayout());
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    l1=new JLabel("USER ID");
    l2=new JLabel("password");
    f1=new JTextField(15);
    f2=new JPasswordField(20);
    b=new JButton("submit");
    status=new JLabel("");
    add(l1);
    add(f1);
    add(l2);
    add(f2);
    add(b);
    add(status);
    b.addActionListener(this);
    setVisible(true);
    }
    public void actionPerformed(ActionEvent e){
        status.setText("WELCOME");
    }

}
public class iambest {
public static void main(String[]args){
    new login();
}
}
