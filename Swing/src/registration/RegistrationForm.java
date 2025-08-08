package registration;


	import java.awt.FlowLayout;
	import java.awt.event.ActionEvent;
	import java.awt.event.ActionListener;
	import javax.swing.*;
	 
	public class RegistrationForm  extends JFrame implements ActionListener {
	    JLabel lblFirstName, lblLastName, lblMobile, lblEmail, lblUsername, lblPassword,img;
	    JTextField txtFirstName, txtLastName, txtMobile, txtEmail, txtUsername;
	    JPasswordField txtPassword;
	    JButton btnRegister,btnCancel;
	   
	 
	    public RegistrationForm() {
	        lblFirstName = new JLabel("Enter First Name:");
	        lblFirstName.setBounds(10, 33, 81, 13);
	        txtFirstName = new JTextField(20);
	        txtFirstName.setBounds(95, 30, 166, 19);
	        lblLastName = new JLabel("Enter Last Name:");
	        lblLastName.setBounds(12, 72, 79, 13);
	        txtLastName = new JTextField(20);
	        txtLastName.setBounds(101, 69, 166, 19);
	        lblMobile = new JLabel("Enter Mobile Number:");
	        lblMobile.setBounds(10, 111, 100, 13);
	        txtMobile = new JTextField(20);
	        txtMobile.setBounds(132, 108, 166, 19);
	        lblEmail = new JLabel("Enter Email ID:");
	        lblEmail.setBounds(10, 159, 69, 13);
	        txtEmail = new JTextField(20);
	        txtEmail.setBounds(112, 156, 166, 19);
	        lblUsername = new JLabel("Enter Username:");
	        lblUsername.setBounds(1037, 8, 78, 13);
	        txtUsername = new JTextField(20);
	        txtUsername.setBounds(1120, 5, 166, 19);
	        lblPassword = new JLabel("Enter Password:");
	        lblPassword.setBounds(1291, 8, 75, 13);
	        txtPassword = new JPasswordField(20);
	        txtPassword.setBounds(1371, 5, 166, 19);
	        btnRegister = new JButton("Register");
	        btnRegister.setBounds(698, 29, 71, 21);
	        btnCancel = new JButton("Cancel");
	        btnCancel.setBounds(774, 29, 63, 21);
	        img=new JLabel();
	        img.setBounds(842, 39, 011, 0);
	        img.setIcon(new ImageIcon("C:\\Users\\lenovo\\Desktop\\html\\pic2.jpg"));
	        //getContentPane().setLayout(null);
	 
	        getContentPane().add(lblFirstName);
	        getContentPane().add(txtFirstName);
	        getContentPane().add(lblLastName);
	        getContentPane().add(txtLastName);
	        getContentPane().add(lblMobile);
	        getContentPane().add(txtMobile);
	        getContentPane().add(lblEmail);
	        getContentPane().add(txtEmail);
	        getContentPane().add(lblUsername);
	        getContentPane().add(txtUsername);
	        getContentPane().add(lblPassword);
	        getContentPane().add(txtPassword);
	        getContentPane().add(btnRegister);
	        
	        JInternalFrame internalFrame = new JInternalFrame("New JInternalFrame");
	        internalFrame.setBounds(0, 0, 53, 34);
	        getContentPane().add(internalFrame);
	        internalFrame.setVisible(true);
	        getContentPane().add(btnCancel);
	        getContentPane().add(img);
	 
	        btnRegister.addActionListener(this);
	        btnCancel.addActionListener(this);
	 
	        setSize(996, 400);
	        setVisible(true);
	        setLocationRelativeTo(null);
	    }
	 
	    public static void main(String[] args) {
	        new RegistrationForm();
	    }
	 
	    @Override
	    public void actionPerformed(ActionEvent e) {
	        if(e.getSource()==btnRegister) {
	         String fn = txtFirstName.getText();
	         String ln = txtLastName.getText();
	         String mb = txtMobile.getText();
	         String em = txtEmail.getText();
	         String un = txtUsername.getText();
	         String ps = new String(txtPassword.getPassword());
	         User user = new User(fn,ln,mb,em,un,ps);
	         this.dispose();
	         JOptionPane.showMessageDialog(this, "you Registration Successfully Login Now!");
	         new LoginFrame(user);
	        }
	        else if(e.getSource()==btnCancel){
	         this.dispose();
	        }
	    }
	}
