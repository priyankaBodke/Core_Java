package java123;

public class staticc_box {
	
	public static void print_sum(int a[])
	{int sum=0;
	for(int i=0;i<a.length;i++) {
		
	sum=sum+a[i];
	}
	System.out.println(sum);
	}
	
		static { 
			int a[]= {1,2,3};
		
		print_sum(a);
		System.out.println("welcome java");
		//static block execute when class enter in memory/load 
}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//staticc_box.print_sum(a);
		
	}

}
