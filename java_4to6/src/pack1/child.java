package pack1;

public class child extends parent {
	public void sum()
	{
		System.out.println("sum is  :"+(a+b));
	}
	public void sub()
	{
		System.out.print("substraction  is"+(a-b));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child ob=new child();
		ob.input();
		ob.sum();
		ob.sub();
	}

}
