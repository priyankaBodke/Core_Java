package file_IO;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderDemo {

	public static void main(String[] args) {
		try {
			FileReader f1=new FileReader("student.txt");
			int ch;
			while(true) {
				ch=f1.read();
				System.out.print((char)ch);
				if(ch==-1)
				{
					break;
				}
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		

	}

}
