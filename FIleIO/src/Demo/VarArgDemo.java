package Demo;
// 
public class VarArgDemo {
	public void sum(int a1,int a2){
	
		System.out.println(a1+a2);
	}
	public void sum(int a1,int a2,int a3) {
		System.out.println(a1+a2+a3);
	}
	public void sum(int...v) {
		System.out.println("total parameter"+v.length);
		int sum=0;
		for(int n:v) {
			sum=sum+n;
		}
		System.out.println(sum);
	}


	public static void main(String...args) {
		VarArgDemo ob1=new VarArgDemo();
		ob1.sum(1,2);
		ob1.sum(3, 4,5);
		ob1.sum(3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,3,34,34,5,5);
		
	}

}
