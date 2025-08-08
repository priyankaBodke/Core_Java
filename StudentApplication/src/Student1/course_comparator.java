package Student1;
import java.util.Comparator;

public class course_comparator implements Comparator <Student> {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	
		public int  compare(Student s1, Student s2) {
			return s1.getCourse().compareTo(s2.getCourse());

}
}
//String n1=s1.getCourse();
//String n2=s2.getCourse();
//return n1.compareTo(n2);
