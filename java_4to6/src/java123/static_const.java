package java123;

public class static_const {
	static int  k=0;
	int m=0;
	static_const()
	{
		k++;
		System.out.println(k);//static variable it cannot losse it value upadate it
		m++;
		System.out.println(m);
		
	}
	public static void main(String arr[])
	{
		static_const ob=new static_const();
		static_const ob1=new static_const();
		static_const ob2=new static_const();
		}

}
