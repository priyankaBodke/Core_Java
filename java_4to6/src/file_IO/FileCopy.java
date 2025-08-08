package file_IO;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCopy {

	public static void main(String[] args) {
		try {
			FileReader f1=new FileReader("student.txt");
			FileWriter f2=new FileWriter("d:\\temp\\newStudent.txt");
			int ch=0;
			int s=0,c=0,d=0,sp=0,n=0;
			while(true) {
				ch=f1.read();
				if(ch>=97 && ch<=122){
					s++;
				}
				else if(ch>=65 && ch<=90){
					c++;
				}
				else if(ch>=48 && ch<=57){
					d++;
				}
				else if(ch==' '){
						sp++;
				}
				else if(ch=='\n'){
						n++;
				}
				if(ch==-1)
					break;
			/*if(ch>=97 && ch<=122)*/
			f2.write((char)ch);
			}
			System.out.println("capital count : "+c);
			System.out.println("small count : "+s);
			System.out.println(" digit: "+d);
			System.out.println("spaces : "+sp);
			System.out.println("lines : "+n);
			
		f1.close();
		f2.close();
		   System.out.print("file copy");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
