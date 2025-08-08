package java123;
import java.util.*;
public class age {
  public void age1(int a)
  {
	  if(a<=15)
	  {
		  System.out.println("now you are tenager");
	  }
	  if((a>16)&&(a<=30))
	  {
		  System.out.println("now you are youngaster");
		  }
	  if(a>=50)
	  {
		  System.out.println("now you are oldest");
		  }
  }
	public static void main(String[] args) {
		int a;
		Scanner x=new Scanner(System.in);
		System.out.println("enter your age");
		a=x.nextInt();
		age ob=new age();
		ob.age1(a);
		}

}
