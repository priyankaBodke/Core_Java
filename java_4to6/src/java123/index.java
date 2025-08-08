package java123;

public class index {
	public void arrayindex(int a[])
	{
		System.out.println("index \t\t number");
		for(int i=0;i<a.length;i++)
		{
			
		    System.out.println(+i+"\t\t"+a[i]+" ");
		}
	}

	public static void main(String[] args) {
		int a[]= {1,2,3,4};
		index ob=new index ();
		ob.arrayindex(a);
	}

}
