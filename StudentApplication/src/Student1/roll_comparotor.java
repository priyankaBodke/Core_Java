package Student1;

import java.util.Comparator;

public class roll_comparotor implements Comparator <Student>{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public int compare(Student s1, Student s2) {
	if(s1. getRoll_no()>s2. getRoll_no())
	{
		return 1;
	}
	else if(s1. getRoll_no()<s2. getRoll_no())
	{
		return -1;
	}
	
		return 0;
	}

}
