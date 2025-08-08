package java123;
import java.util.Scanner;

public class max_and_min {
	int m=0;
	
	public void max(int a[])
	{  
		for(int i=0;i<a.length;i++)
		{
			if(a[i]>m)
				m=a[i];
		}
	
        System.out.println("max number is"+m);
	}
	public void minn(int a[])
	{  int min=a[0];
		for(int i=0;i<a.length;i++)
		{
			if(a[i]<min)
				min=a[i];
		}
	
        System.out.println("minimum number is"+min);
	}
	public void search(int a[])
	{
		int k=12;
		Boolean c =false;
		for(int i=0;i<a.length;i++)
		{
			
			if(a[i]==k)
			{
				c=true;
				break;
			}
		}
		if(c)
			System.out.println("found");
		else
			System.out.println("not found");
			
	}
	public void frequancy(int a[])
	{
		int k=12;
		int c=0;
		for(int i=0;i<a.length;i++)
		{
			
			if(a[i]==k)
			{
				c++;
			
			}
		}
		if(c>0)
			System.out.println("found"+c);
		else
			System.out.println("not found");
			
	}
	
	
	public static void main(String[] args) {
		
        	int []a=new int[5];
        	Scanner x=new Scanner(System.in);
        			for(int i=0;i<a.length;i++)
        			{
        				a[i]=x.nextInt();
        				
        			}
        	max_and_min ob=new max_and_min ();
		ob.max(a);
		ob.minn(a);
		ob.search(a);
		ob.frequancy(a);
	}

}
