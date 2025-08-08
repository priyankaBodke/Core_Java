package java123;

public class delete {
	public void del(int[] a) {
		
	
	System.out.print("original array");
    for(int i=0;i<a.length;i++)
	{
         System.out.print(a[i]+" ");
	}
     System.out.println();
     //delte first
    int length=a.length;
	for(int i=0;i<length-1;i++)
	{
          a[i]=a[i+1];
	}
// resizing array
   int [] a1=new int[length-1];
    for(int i=0;i<a1.length;i++)
    {
     a1[i]=a[i];
     
   }
//display the modify array
System.out.println("Modify array after delete");
for(int i=0;i<a1.length;i++)
{
  System.out.print(a1[i]+" ");
}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int []a={1,4,7,8};
		delete ob=new delete();
		ob.del(a);
	}

}
