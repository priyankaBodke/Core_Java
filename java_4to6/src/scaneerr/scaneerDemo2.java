package scaneerr;


	

	import java.io.FileNotFoundException;
	import java.io.FileReader;
	import java.util.Scanner;

	public class scaneerDemo2 {

		public static void main(String[] args) throws FileNotFoundException {
			FileReader f1=new FileReader("student.txt");
			Scanner sc=new Scanner(f1);
			System.out.println(sc.nextLine());

		}

	}

