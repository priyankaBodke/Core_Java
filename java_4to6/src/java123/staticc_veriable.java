package java123;

public class staticc_veriable {
	//non static and instance variable
	int a=10,b=11;
	static int p=111,q=122;//static variable and call by class name
	public void disp()
	{
		System.out.println(a+" "+b);
		System.out.println(p+" "+q);
	}
	public static void disp2()/*non static method can assess static 
	variable but static method cannot asscess 
	non static variable only access static variable */
	{
		System.out.println("non static method and variable");
		//System.out.println(a+" "+b);
		System.out.println(p+" "+q);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		staticc_veriable ob=new staticc_veriable ();
	ob.disp();
	//ob.disp2();//it aceess ans work but it return to class so not applicable
	disp2();//direct access static method
	staticc_veriable.disp2();//class name access
	System.out.println(staticc_veriable.p+" "+staticc_veriable.q);////acess by class name satic method
	}

}
