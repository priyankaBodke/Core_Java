package encapsulationn;

public class student {
	private int roll_no;
	private String name;
	private float per;
	public int getRoll_no() {
		return roll_no;
	}
	public void setRoll_no(int roll_no) {
		if(roll_no>0) {
		this.roll_no = roll_no;
		}
		else {
			System.out.println("enter valid roll number");
		}
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPer() {
		return per;
	}
	public void setPer(float per) {
		this.per = per;
	}

}
