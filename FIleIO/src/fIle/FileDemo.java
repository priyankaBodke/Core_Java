package fIle;

import java.io.FileWriter;
import java.io.IOException;

public class FileDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stubFile
		FileWriter f1=null;
		try {
			 f1=new FileWriter("resume.txt");
			f1.write("name : priyanka");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
		f1.close();
		}catch(IOException e) {
			System.out.print(e);
		}
              
	}

}
