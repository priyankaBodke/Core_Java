package java123;
import java.util.*;
public class insert {
public void insert_first(int a[])
{
	int k=10,i;
	int[]a1=new int[a.length+1];
			a1[0]=k;
			
			for( i=0;i<a.length;i++)
			{
				
				a1[i+1]=a[i];
			}
			for( i=0;i<a1.length;i++)
			{
				
				System.out.print(a1[i]+" ");
			}
}
			public void insert_end(int a[])
			{
				int k=2,i;
				int a1[]=new int[a.length+1];
				for(i=0;i<a.length;i++)
				{
					a1[i]=a[i];
				}
				a1[a1.length-1]=k;
				for(i=0;i<a1.length;i++)
				{
					System.out.println();
				}
			}

	public static void main(String[] args) {
		
		int n;
		Scanner x=new Scanner(System.in);
		System.out.println("enter the size of array");
		n=x.nextInt();
		int [] a=new int[n];
		
		System.out.println("enter the elements  of array");
     for(int i=0;i<a.length;i++)
     {
    	 
    	 a[i]=x.nextInt();
     }
     insert ob=new insert();
    //3 ob.insert_first(a);
     
     ob.insert_end(a);
	}

}
