package java123;

public class search {
  public void arraysearch(int a[])
  {
	  int k=6;boolean c=false;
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
	public static void main(String[] args) {
		int a[]= {1,2,3,4,66};
		search ob=new search();
		ob.arraysearch(a);

	}

}
