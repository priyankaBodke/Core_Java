package java123;

public class arraysum {
 public void sum(int a[])
 {    int sum=0;
	 for(int i=0;i<a.length;i++)
	 {
		 sum=sum+a[i];
	 }
	 System.out.print("sum is"+sum);
 }
	public static void main(String[] args) {
		int []a= {1,2,3,4};
		
		arraysum ob=new arraysum();
		ob.sum(a);
	}

}
