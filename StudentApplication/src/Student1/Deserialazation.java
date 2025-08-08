package Student1;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Deserialazation {

	public static void main(String[] args) {
		try {
		FileInputStream fis=new FileInputStream("employee.ser");
		ObjectInputStream ois=new ObjectInputStream(fis);
		EmployeeSrialization e1=(EmployeeSrialization)ois.readObject();
		System.out.print(e1);
		}catch(Exception e) {
			System.out.print(e);
		}

	}

}
