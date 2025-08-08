package inheruatancee;
interface  a1
{
	public void disp(); 
	
}
class b implements  a1
{
	

	@Override
	public void disp() {
		// TODO Auto-generated method stub
		System.out.print("class a");
	}
	
} 
class c extends b implements a1
{

	@Override
	public void disp() {
		System.out.print("class c");
		// TODO Auto-generated method stub
		
	}
	
	

}
 class diamond {

	 
		
	public static void main(String[] args) {
		
		c ob=new c();
		ob.disp();
		
	}

		
	}
	


