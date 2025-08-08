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

public class Login extends JFrame implements ActionListener{
	JLabel lusername,lpassword;
	JTextField tlusername;
	JPasswordField tlpassword;
	JButton btnlogin,btncancle,btnregister;
	static User user;
	private JLabel lblNewLabel;
	public Login(User user) {
		this.user=user;
		lusername=new JLabel("     Enter username");
		lusername.setBounds(10, 76, 137, 13);
		tlusername=new JTextField(20);
		tlusername.setBounds(157, 73, 166, 19);
		lpassword=new JLabel("Enter password");
		lpassword.setBounds(34, 131, 113, 13);
		tlpassword=new JPasswordField(20);
		tlpassword.setBounds(168, 128, 166, 19);
		btnlogin=new JButton("Login");
		btnlogin.setBounds(55, 198, 113, 21);
		btncancle=new JButton("Cancle");
		btncancle.setBounds(204, 198, 105, 21);
		btnregister=new JButton("Register Now");
		getContentPane().setLayout(null);
		
		getContentPane().add(lusername);
		getContentPane().add(tlusername);
		getContentPane().add(lpassword);
		getContentPane().add(tlpassword);
		getContentPane().add(btnlogin);
		getContentPane().add(btncancle);
		add(btnregister);
		
		lblNewLabel = new JLabel("      Login From");
		lblNewLabel.setBounds(120, 30, 189, 13);
		getContentPane().add(lblNewLabel);
		
		btnlogin.addActionListener(this);
		btncancle.addActionListener(this);
		btnregister.addActionListener(this);
		
		
		setSize(400,400);
		setVisible(true);
		setTitle("Login From");
		setLayout(new FlowLayout());
		
	}
	public static void main(String args[]) {
		new Login(user);
	}


	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource()==btnlogin) {			
			String ur=lusername.getText();
			String ps=new String(tlpassword.getPassword());
			if(ur.equals(user.Username)&& ps.equals(user.password)) {
				JOptionPane.showMessageDialog(this, "Login succesfully");
			}			
			else {
				JOptionPane.showMessageDialog(this,"Invalid password and Username");
			}
		}
		else if(e.getSource()==btncancle) {
			this.dispose();
		}
		else if(e.getSource()==btnregister) {
			new Registration();
		}
		
	}

}
