package Collection;

import java.util.ArrayList;

class stu
{
	private String name;
	  private int roll_no;
	  private int marks;
	  stu(String name,int roll_no,int marks)
	  {
		  this.name=name;
		  this.roll_no=roll_no;
		  this.marks=marks;
	  }
  public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRoll_no() {
		return roll_no;
	}
	public void setRoll_no(int roll_no) {
		this.roll_no = roll_no;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}

}
public class encpsulation_student {

	public static void main(String[] args) {
		ArrayList<stu> su=new ArrayList<stu>();
		su.add(new stu("sid",12,200));
		su.add(new stu("priya",13,200));
		su.add(new stu("kajsl",14,200));
		su.add(new stu("shaku",12,200));
		System.out.println("Name \t\t\t Roll_No \t Marks");
		System.out.println("==================================================== ");
for(int i=0;i<su.size();i++)
{
	System.out.println(su.get(i).getName()+"\t\t\t"+su.get(i).getRoll_no()+"\t\t\t"+su.get(i).getMarks());
	}
}

}
