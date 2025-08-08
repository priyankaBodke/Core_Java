package megha_mam;
import java.util.HashMap;
public class mock {

	
	public static void main(String[] args) {
		int a[]= {1,2,3,4};
		String a1[]= {"priyanka","siddhi","kajal","rani"};
		HashMap<String,Integer> h1=new HashMap<>();
		for(int i=0;i<a.length;i++)
		{
			h1.put(a1[i],a[i]);
		}
		System.out.print(h1);

	}

}
