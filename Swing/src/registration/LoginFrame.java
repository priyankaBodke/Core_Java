package registration;

 import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginFrame extends JFrame implements ActionListener {
 JLabel lblusername, lblpassword;
 JTextField txtusername;
 JPasswordField txtpassword;
 JButton btnlogin, btncancel;
 
 User user;
 
 public LoginFrame(User user) {
  this.user = user;
  lblusername = new JLabel("Enter user Name ");
  lblpassword = new JLabel("Enter Password ");
  txtusername = new JTextField(20);
  txtpassword = new JPasswordField(20);
  btnlogin = new JButton("Login");
  btncancel = new JButton("Cancel");
  
  
  add(lblusername);
  add(txtusername);
  add(lblpassword);
  add(txtpassword);
  add(btnlogin);
  add(btncancel);
  
  // Register the button for event handling
  btnlogin.addActionListener(this);
  btncancel.addActionListener(this);
  
  setSize(400,300);
  setVisible(true);
  setTitle("My Login Frame ");
  setLocationRelativeTo(null);
  setLayout(new FlowLayout());
 }
 

 @Override
 public void actionPerformed(ActionEvent e) {
  if(e.getSource()==btnlogin) {
   String un = txtusername.getText();
   String ps = new String(txtpassword.getPassword());
   if(un.equals(user.username) && ps.equals(user.password)) {
    //System.out.println("Success");
    JOptionPane.showMessageDialog(this, "Login Successfull!");
   }
   else {
    //System.out.println("Invalid");
    JOptionPane.showMessageDialog(this, "Invalid username or password");
   }
  }
  else if(e.getSource()==btncancel) {
   this.dispose();
  }
 }
}

	


