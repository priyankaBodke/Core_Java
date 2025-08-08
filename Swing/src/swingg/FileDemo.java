package swingg;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class FileDemo extends JFrame implements ActionListener {

	JLabel lblfilename;
	JTextArea txtfilecontent;
	JButton btnfile,btncount;
	JTextField txtfield;
	String s1="";
	FileDemo(){
		lblfilename=new JLabel("enter file name");
		txtfilecontent = new JTextArea(2,30);
		btnfile =new JButton("Read file");
		btncount =new JButton("count");
		txtfield=new JTextField(30);
		// add elements inside  frame
		add(lblfilename);
		add(txtfield);
		add(txtfilecontent);
		add(btnfile);
		add(btncount);
		
		//rgister button for event handling
		btnfile.addActionListener(this);
		btncount.addActionListener(this);
		// set default size
		setSize(300,200);
		setTitle("File handling GUI Demo");
		setVisible(true);
		setLayout(new FlowLayout());
		setLocationRelativeTo(null);
	}
		@Override
	public void actionPerformed(ActionEvent e) {
			if(e.getSource()==btnfile) {
				try {
					FileReader f1=new FileReader(txtfield.getText());
					int ch;
					
					while(true) {
						ch=f1.read();
						if(ch==-1)
							break;
						s1=s1+(char)ch;
					}
					txtfilecontent.setText(s1);
				}catch(IOException e1) {
					e1.printStackTrace();
				}
			}
			else {
					JOptionPane.showMessageDialog(this, "total chaeacter"+s1.length());
				}
	}
		public static void main(String arr[]) {
			new FileDemo();
		}

}
