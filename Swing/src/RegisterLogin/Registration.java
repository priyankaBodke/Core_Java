package RegisterLogin;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Registration extends JFrame implements ActionListener{
	JLabel rfname,rlname,rmobile,remail,rusername,rpassword;
	JTextField tfname,tlname,tmobile,temail,tusername;
	JPasswordField tpassword;
	JButton brgister,bcancle;
	private JLabel lblNewLabel;
 public Registration() {
	 rfname=new JLabel("Enter First name");
	 rfname.setBounds(27, 65, 109, 13);
	 tfname=new JTextField(20);
	 tfname.setBounds(146, 62, 166, 19);
	 rlname=new JLabel("Enter last name");
	 rlname.setBounds(27, 102, 105, 13);
	 tlname=new JTextField(20);
	 tlname.setBounds(156, 99, 181, 19);
	 rmobile=new JLabel("Enter mobile Number");
	 rmobile.setBounds(27, 138, 130, 13);
	 tmobile=new JTextField("");
	 tmobile.setBounds(166, 135, 135, 19);
	 remail=new JLabel("Enter youe email");
	 remail.setBounds(27, 175, 109, 13);
	 temail=new JTextField(20);
	 temail.setBounds(171, 172, 166, 19);
	 rusername=new JLabel("Enter username");
	 rusername.setBounds(27, 218, 106, 13);
	 tusername=new JTextField(20);
	 tusername.setBounds(166, 215, 166, 19);
	 rpassword=new JLabel("Enter your password");
	 rpassword.setBounds(27, 262, 127, 13);
	 tpassword=new JPasswordField(20) ;
	 tpassword.setBounds(171, 259, 166, 19);
	 brgister=new JButton("Register");
	 brgister.setBounds(106, 306, 119, 21);
	 bcancle=new JButton("Cancle");
	 bcancle.setBounds(249, 306, 83, 21);
	 getContentPane().setLayout(null);
	 getContentPane().add(rfname);
	 getContentPane().add(tfname);
	 getContentPane().add(rlname);
	 getContentPane().add(tlname);
	 getContentPane().add(rmobile);
	 getContentPane().add(tmobile);
	 getContentPane().add(remail);
	 getContentPane().add(temail);
	 getContentPane().add(rusername);
	 getContentPane().add(tusername);
	 getContentPane().add(rpassword);
	 getContentPane().add(tpassword);
	 getContentPane().add(brgister);
	 getContentPane().add(bcancle);
	 
	 lblNewLabel = new JLabel("Registration From");
	 lblNewLabel.setBounds(126, 16, 146, 13);
	 getContentPane().add(lblNewLabel);
	 brgister.addActionListener(this);
	 bcancle.addActionListener(this);
	 setSize(400,400);
	 setVisible(true);
 }
	public static void main(String[] args) {
		new Registration ();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==brgister) {
			String fn=tfname.getText();
			String ln=tlname.getText();
			String mob=tmobile.getText();
			String em=temail.getText();
			String ur=tusername.getText();
			String ps=new String(tpassword.getPassword());
			User user=new User(fn,ln,mob,em,ur,ps);
			JOptionPane.showMessageDialog(this, "Registration succefull now login");
			new Login(user);
		}
		else if(e.getSource()==bcancle) {
			this.dispose();
		}
	}

}
