package fIle;

import java.io.FileWriter;
import java.io.IOException;

public class FileDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 //try with resourses then no need to close the resourses (f1)// f1.close()
		try(FileWriter f1=new FileWriter("Resume2.txt")){
			f1.write("name : priya");
		}
		catch(IOException e) {
			System.out.print(e);
		}
		
	}

}

