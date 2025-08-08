// interface have all methods are abstaract means by defalute abstract
//its public and only abstract method 
package pack1;
interface abc
{

	public void disp1();
	public void disp2();
}
public class interfacee implements abc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		interfacee ob=new interfacee();
		ob.disp1();
		ob.disp2();
	}

	@Override
	public void disp1() {
		System.out.println(" display 1");
		
	}

	@Override
	public void disp2() {
		// TODO Auto-generated method stub
		System.out.println(" display 2");
		
	}

}
