package fIle;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandonFileAceesDemo {
	public static void Main(String []arr) {
		//file opening mode,
		//r-> read
		//w->write
		//a->append
		try {
			RandomAccessFile f2=new RandomAccessFile("Resume2.txt","r");
			int ch;
			ch=f2.read();
			System.out.println((char)ch);
			//seek method file pointer to specified place
			f2.seek(7);
			ch=f2.read();
			System.out.println((char)ch); 
			//getFilePointer method returns the filr pointer position inside the file
			System.out.println(f2.getFilePointer());
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
