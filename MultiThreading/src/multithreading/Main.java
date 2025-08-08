package multithreading;
public class Main {
	public static void main(String[] args) {
		GenerateRandomNumber a1=new GenerateRandomNumber();
		a1.start();
		EvenNumber a2=new EvenNumber();
		a2.start();

	}

}
