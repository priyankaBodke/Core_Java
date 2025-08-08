package swingg;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Demo2  extends JFrame implements ActionListener{

	    JLabel a1;
		JTextField t1;
		JButton b1;
		Demo2(){
			a1=new JLabel("Enter your name");
			t1=new JTextField(30);
			b1=new JButton("ok");
			add(a1);
			add(t1);
			add(b1);
			b1.addActionListener(this);
			setSize(400,300);
			setTitle("My application");
			setVisible(true);
			setLayout(new FlowLayout());
		}
		public static void main(String arr[]) {
			Demo2 d1=new Demo2();
			
		}
		@Override
		public void actionPerformed(ActionEvent e) {
			String n=t1.getText();
			System.out.print(n+" you clicked the button!!!!!");
			
		}
		
}


