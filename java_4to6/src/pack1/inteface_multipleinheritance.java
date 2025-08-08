package pack1;
interface add
{
	public void addd();
	}
interface sub
{
	public void subb();
	}
interface mul
{
	public void mull();
	}
interface div
{
	public void divv();
	}
interface rem
{
	public void remm();
	}
public class inteface_multipleinheritance implements add,sub,mul,div,rem{
 
	int a=10,b=2;
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		inteface_multipleinheritance ob=new inteface_multipleinheritance();
		ob.subb();
		ob.remm();
		ob.divv();
		ob.mull();
		ob.addd();
		
	}

	@Override
	public void remm() {
		// TODO Auto-generated method stub
		System.out.println("reminder is "+(a%b));
		
	}

	@Override
	public void divv() {
		System.out.println("div is "+(a/b));
		
	}

	@Override
	public void mull() {
		System.out.println("multiplication is "+(a*b));
		
	}

	@Override
	public void subb() {
		// TODO Auto-generated method stub
		System.out.println("sub is "+(a-b));
		
	}

	@Override
	public void addd() {
		System.out.println("sum is "+(a+b));
		
	}

}
