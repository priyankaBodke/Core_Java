package java123;

public class deletearrray {
public void delete(int a[])
{
System.out.print("original array");
for(int i=0;i<a.length;i++)
{
     System.out.print(a[i]+" ");
}
 System.out.println();
 //delte at any position
int pos=0;
int length=a.length;
for(int i=pos;i<length-1;i++)
{
  a[i]=a[i+1];

}
//creating new array to holdvmodified array
int[]a1=new int [length-1];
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
		int a[]= {1,3,6,7,8};
		deletearrray ob=new deletearrray ();
		ob.delete(a);

	}

}
