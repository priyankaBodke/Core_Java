package fIle;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFromFile {

	public static void main(String[] args) {
		FileReader f1;
		int ch=0;
		try {
			f1=new FileReader("resume.txt");
			while(true) {
				ch=f1.read();
				if(ch==-1) {
					System.out.println("End of File");
					break;
				}
				System.out.print((char)ch);
			}
		}catch(FileNotFoundException e) {
			e.printStackTrace();
		}catch(IOException e) {
			e.printStackTrace();
		}

	}

}
