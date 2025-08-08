package Collection;

import java.util.Arrays;

interface abc
{
   String disp(String xyz);	
   
  

}

public class lamda_string {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		abc ab=(xyz)->
		{
			//StringBuffer bf1 =new StringBuffer(xyz);
			return "welcome in"+xyz;
		};
		abc ab1=(xyz)->
		{
			StringBuffer bf1 =new StringBuffer(xyz);
			return bf1.reverse().toString();
		};
		abc ab2=(xyz)->
		{
			int a[]= {1,2,3,4};
			int max=0;
			for(int i=0;i<a.length;i++)
			{
				if(a[i]>max)
				{
					max=a[i];
				}
			}
			System.out.print(Arrays.toString(a));
			System.out.println();
			return "maximum is "+max;
		};
		
 String k=ab.disp(" india");
 System.out.println(k);
 String k1=ab1.disp("priya");
 System.out.println(k1);
 String k2=ab2.disp(" ");
 System.out.println(k2);
	}

}

