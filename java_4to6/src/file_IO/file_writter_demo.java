package file_IO;
import java.io.FileWriter;
import java.io.IOException;
public class file_writter_demo {
	public static void main(String[] args) {
		try {
			FileWriter f1=new FileWriter("student.txt");//this is checked exception
			f1.write("101,'Siddhi','pune','9898989898','sid@gmail.com','java','1000','500','500'");
			f1.write("102,'siddhi','pune','9898989898','sid@gmail.com','python','1000','500','500'");
			f1.close();
		} catch (IOException e) {			
			e.printStackTrace();
		}
	}
}
