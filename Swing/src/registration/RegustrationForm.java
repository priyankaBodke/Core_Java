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

public class RegustrationForm extends JFrame implements ActionListener {

	JLabel Fname,Lname,mob,email,username,pass;
	JTextField txtfname,txtlname,txtmob,txtemail,txtusername;
	JPasswordField txtpass;
	JButton btnlogin,btncancle;
	public RegustrationForm() {
		Fname=new JLabel("enter first name");
		Lname=new JLabel("enter last name");
		mob=new JLabel("enter last name");
		email=new JLabel("enter last name");
		username=new JLabel("enter last name");
		pass=new JLabel("enter last name");
		txtfname=new JTextField(20);
		txtlname=new JTextField(20);
		txtmob=new JTextField(20);
		txtemail=new JTextField(20);
		txtusername=new JTextField(20);
		txtpass=new JPasswordField(20);
		btnlogin=new JButton("login");
		btncancle=new JButton("cancle+");
		add(txtfname);
		add(txtlname);
		add(txtmob);
		add(txtemail);
		add(txtusername);
		add(txtpass);
		add(btnlogin);
		add(btncancle);
		add(Fname);
		add(Lname);
		add(mob);
		add(email);
		add(username);
		add(pass);
		
		btnlogin.addActionListener(this);
		btncancle.addActionListener(this);
		setSize(400,200);
		setVisible(true);
		setTitle(" my registration Frame");
		setLayout(new FlowLayout());
	}
	public static void main(String[] args) {
         new RegustrationForm();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==btnlogin) {
			String fn= txtfname.getText();	
			String ln= txtlname.getText();	
			String mb= txtmob.getText();	
			String em= txtemail.getText();	
			String ur= txtusername.getText();	
			String ps= new String((txtpass).getPassword());	
			if(ur.equals("student")&& ps.equals("pass123"));
			{
				JOptionPane.showMessageDialog(this,"you are regiater");
			}
			
				
		}
		
	}

}
