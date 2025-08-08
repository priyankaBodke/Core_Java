package colletion_rev;

class student{
	int id;
	public int hashCode() {
		return id+50;
	}
	public boolean equals(Object ob) {
		if(this==ob) {
			return true;
		}
		student st=(student)ob;
		if(this.id==st.id) {
			return true;
		}
		return false;
	}
}
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
student f1=new student();
student f2=new student();
f1.id=100;
System.out.println(f1.hashCode());
f2.id=200;
System.out.println(f2.hashCode());
System.out.println(f1.equals(f2));
	}

}
