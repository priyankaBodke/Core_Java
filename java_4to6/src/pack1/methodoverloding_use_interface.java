package pack1;
interface aa
{   int a=10,b=9,c=8;
	public void sum(int a);
	public void sum(double a);
	public void sum(float a);
	public void sum(long a);
	
	}

public class methodoverloding_use_interface implements aa{
	int a=10,b=9;
	
	public static void main(String[] args) {
		
		methodoverloding_use_interface ob=new methodoverloding_use_interface();
		ob.sum(12);
		ob.sum(12.33);
		ob.sum(12.3322);
		ob.sum(1222.3322);
	}

	@Override
	public void sum(int a) {
		System.out.println(a);
		// TODO Auto-generated method stub
		
	}

	@Override
	public void sum(double a) {
		// TODO Auto-generated method stub
		System.out.println(a);
	}

	@Override
	public void sum(float a) {
		// TODO Auto-generated method stub
		System.out.println(a);
	}

	@Override
	public void sum(long a) {
		// TODO Auto-generated method stub
		System.out.println(a);
	}

	

	
}
