package swingg;

import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;


public class Demo {

	public static void main(String[] args) {
		JFrame f1=new JFrame();
		JLabel a=new JLabel("enter your name");
		JTextField t1=new JTextField(30);
		JButton b=new JButton("ok");
		f1.add(a);
		f1.add(t1);
		f1.add(b);
		f1.setLayout(new FlowLayout());
		f1.setTitle("My First Window Application");
		f1.setSize(600,400);
		f1.setVisible(true);

	}

}
