package Collection;

import java.util.Arrays;

interface lambda
{
    public void disp();	
}
public class lambda_expresstion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		lambda ob=()->
		{
			System.out.println("lambda function");
		};
		lambda ob1=()->
		{
			System.out.println("lambda function and its example");
			//System.out.println(Arrays.toString(a));
		};
		
		ob.disp();
		ob1.disp();
		
	}

}
	