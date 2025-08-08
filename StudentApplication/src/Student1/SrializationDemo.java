package Student1;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SrializationDemo {

	public static void main(String[] args) {
		// Converting java object into sequance of bytes
		//Serialization
		//for serialization,java has built in clasees
		//inside java.io pacakage
		//ObjectOutOutStream
		//FileOutputStram
		try {
			FileOutputStream fout=new FileOutputStream("employee.ser");
			EmployeeSrialization e1=new EmployeeSrialization(1001,"priyanka",2000);
			ObjectOutputStream oos=new ObjectOutputStream (fout);
			oos.writeObject(e1);
			System.out.print("Srialization perform");
		} catch (IOException e) {
			
			e.printStackTrace();
		}

	}

}
