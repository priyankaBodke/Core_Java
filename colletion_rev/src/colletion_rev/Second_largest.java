package colletion_rev;

import java.util.Scanner;

public class Second_largest {

	public static void main(String[] args) {
		xyz ob=new xyz();
		ob.slarge();

	}

}
class xyz{
	public void max() {
		int a[]={10,0,20,30,40,50,60,70,80,90,100};
		int max=0;
	         
	 	for(int i=0;i<a.length;i++)
	            {
	                    if(a[i]>max)
	                     max=a[i];
	             }
	         System.out.println("maximum number is "+max);
	         
	}
	public void find() {
		int a[]={1,2,5};
		int c;
		  Scanner x=new Scanner(System.in);
		c=x.nextInt();

			         
		 	for(int i=0;i<a.length;i++)
		            {
		               if(a[i]==c)
		               {
		                                
		       		  System.out.println(c+" found at" +i);
					  
		             }  
					 
					 }
	}
	public void slarge() {
		int[] numbers= {11,22,33,44};
		int max=0,smax=0;
		for(int i=0;i<numbers.length;i++)
		{
			if(numbers[i]>max) {
				smax=max;
				max=numbers[i];
			}
		}
		System.out.print(smax);
	}
	
}
