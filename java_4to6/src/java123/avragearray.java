package java123;

public class avragearray {
	public void avrage(int a[])
	{
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		System.out.println(sum);
		System.out.println("avrag is"+(sum/a.length));
	}

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		avragearray ob=new avragearray();
       ob.avrage(a);
	}

}
