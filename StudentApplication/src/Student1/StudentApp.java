package Student1;
import java.util.*;
public class StudentApp {
	 static Scanner sc;
	 static ArrayList <Student>studentList;
public static void addStudent()
{
	int r,f,p,p1;
	String n,a,e,m,c;
	System.out.println("enter student roll number");
	r=sc.nextInt();
	System.out.println("enter student name\n");
	n=sc.next();
	System.out.println("enter student address");
	a=sc.next();
	System.out.println("enter student email ");
	e=sc.next();
	System.out.println("enter student mobile");
	m=sc.next();
	System.out.println("enter student course");
	c=sc.next();
	System.out.println("enter student fees");
	f=sc.nextInt();
	System.out.println("enter student pending fee");
	p=sc.nextInt();
	System.out.println("enter student paid fee");
	p1=sc.nextInt();
	Student ss=new Student(r,n,a,m,e,f,c,p,p1);
	studentList.add(ss);
	
}
	//public static void main(String[] args) {
		// TODO Auto-generated method stub
public StudentApp () {
		int opt=0;
		studentList = new ArrayList<Student>();
	sc=new Scanner(System.in);
do {
	System.out.println("\n 1.Add");
	System.out.println("2.show");
	System.out.println("3.delete");
	System.out.println("4.update");
	System.out.println("5 . pending fees");
	System.out.println("6 . java student");
	System.out.println("7. python student");
	System.out.println("8 . paid fees");
	System.out.println("9. living in pune");
	System.out.println("10.sort by fees");
	System.out.println("11.sort by roll_no ");
	System.out.println("12.sort by course ");
	System.out.println("13.sort by name");
	System.out.println("14.exite");
	System.out.println("\n enter your options");	
	opt=sc.nextInt();
	switch(opt) {
	case 1:addStudent();
	break;
	case 2:showStudent();
	break;
	case 3:deleteStudent();
	break;
	case 4:updateStudent();
	break;
	case 5:total_pending_Student();
	break;
	case 6:javaStudent();
	break;
	case 7:pythonStudent();
	break;
	case 8:paid_fees();
	break;
	case 9:pune_stud();
	break;
	case 10:sort_by_fees();
	break;
	case 11:sort_by_roll();
	break;
	case 12:sort_by_course();
	break;
	case 13:sort_by_name();
	break;
	
	
	
	}
}while(opt!=18);
	}

	
	
	private static void sort_by_name() {
		// TODO Auto-generated method stub
		Collections.sort(studentList,new name_comparator());
		for(Student s:studentList)
		{
			System.out.println(s);
		}
	}
	private static void sort_by_course() {
		Collections.sort(studentList,new course_comparator());
		for(Student s:studentList)
		{
			System.out.println(s);
		}
		
	}
	private static void sort_by_roll() {
		// TODO Auto-generated method stub
		Collections.sort(studentList,new roll_comparotor() );
		for(Student s:studentList)
		{
			System.out.println(s);
		}
		
	}
	private static void sort_by_fees() {
		Collections.sort(studentList);
		for(Student s:studentList)
		{
			System.out.println(s);
		}
		
	}
	private static void pune_stud() {
		for(Student s1 : studentList)
		{
			if(s1.getAddress().equals("pune"))
			{
				System.out.println(s1.getName());
			}
		}
		
		
	}
	private static void paid_fees() {
		System.out.print("\n paid_fees ");
		System.out.println("\n--------------");
		int sum=0;
		 for (Student s1 : studentList) {
		        System.out.println("Paid Fees of Student Roll No " + s1.getRoll_no() + ": " + s1.getPaid_fees());
		        sum += s1.getPaid_fees(); 
		    }
		    System.out.println("Total Paid Fees: " + sum);
		
	}
	private static void total_pending_Student() {
		System.out.print("\n pending_fees ");
		System.out.println("\n--------------");
		int sum=0;
		 for (Student s1 : studentList) {
		        System.out.println("Pending Fees of Student Roll No " + s1.getRoll_no() + ": " + s1.getPending_fees());
		        sum += s1.getPending_fees(); // Add pending fees directly to the sum
		    }
		    System.out.println("Total Pending Fees: " + sum);
		
	}
	private static void javaStudent() {
		System.out.print("\n ROll  name  Address  Number  email  fees  course   pending_fees ");
		System.out.println("\n---------------------------------------------------------------");
		for(Student s1 : studentList)
		{
			if(s1.getCourse().equals("java"))
			{
				System.out.println(s1);
			}
		}
	}
	private static void pythonStudent() {
		System.out.print("\n ROll  name  Address  Number  email  fees  course   pending_fees ");
		System.out.println("\n---------------------------------------------------------------");
		for(Student s1 : studentList)
		{
			if(s1.getCourse().equals("python"))
			{
				System.out.println(s1);
			}
		}
		
	}
	public   static void updateStudent() {
		System.out.println("enter student updated roll number");
		int r=sc.nextInt();
		sc.nextLine();
		int f,p,p1;
		String n,a,e,m,c;
		for(Student s : studentList) {
			if(s.getRoll_no()==r)
		
			{
				System.out.println("enter student updated name\n");
				s.setName(sc.nextLine());
				System.out.println("enter student updated address");
				s.setAddress(sc.next());
				System.out.println("enter student updated email ");
				s.setEmail(sc.next());
				System.out.println("enter student updated  mobile");
				m=sc.next();
				s.setMob(m);
				System.out.println("enter student updated course");
				c=sc.next();
				s.setCourse(c);
				System.out.println("enter student updated fees");
				f=sc.nextInt();
				s.setFees(f);
				System.out.println("enter student updated pending fee");
				p=sc.nextInt();
				s.setPending_fees(p);
				System.out.println("enter student paid fee");
				p1=sc.nextInt();
				s.setPaid_fees(p1);
				
				System.out.println("student updated");
			}
		}
	}
	public  static void deleteStudent() {
		System.out.print(" enter roll no to delete");
		int r=sc.nextInt();
		/*Iterator i1=studentList.iterator();
		while(i1.hasNext()) {
			Student ss=(Student)i1.next();
			if(ss.roll_no==r)
			{
				i1.remove();roll_no;
			}
		}*/
		for(Student s1 : studentList) {
			if(s1.getRoll_no()==r)
			{
				studentList.remove(s1);
				System.out.println("student is deleted");
			}
			
		}
	}
	private static void showStudent() {
		System.out.print("\n ROll   name   Address   mobile  Number   email   fees   course    pending_fees   paid fees");
		System.out.println("\n-------------------------------------------------------------------------------------");
		/*System.out.print(studentList);
		for(Student ss:studentList)
		{
			System.out.print(ss);
		}*/
		
	
	Iterator<Student>i1=studentList.iterator();
	while(i1.hasNext()) {
		System.out.println(i1.next());
	}
	}

}
