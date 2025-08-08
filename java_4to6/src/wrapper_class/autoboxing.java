package wrapper_class;
//autoboxing primitive to object
//primitive defalult value present and inistalize it
public class autoboxing {

	public static void main(String[] args) {
  int m=600;
  int n=700;
  Integer k=new Integer(m);//dplicated //first way
  Integer x=n;//second way
  System.out.println("primitive :"+m);
  System.out.println("object :"+k);
  System.out.println("second primitive  :"+n);
  System.out.println("second object :"+x);

	}

}
