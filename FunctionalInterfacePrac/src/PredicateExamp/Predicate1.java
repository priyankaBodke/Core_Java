package PredicateExamp;
// funactional interfce they have test() abstact method it return type is bollean (T/F)
// And
//or
//negate
import java.util.function.Predicate;

public class Predicate1 {

	public static void main(String[] args) {
		//		Predicate<Integer> iseven=(i)->(i%2==0);
		//	System.out.println(iseven.test(41));
		/*	Predicate<Integer> iseven=new Predicate<Integer>() {

			@Override
			public boolean test(Integer t) {
				if(t%2==0) {
					return true;
				}
				return false;
			}

		};
		System.out.println(iseven.test(30));*/
		/*Predicate<Integer> isprime=new Predicate<Integer>(){

			@Override
			public boolean test(Integer n) {
				int i;
				for(i=2;i<=n;i++) {
					if(n%i==0) {
						break;
					}

				}
				if(i==n) {
					return true;
				}				
				return false;
			}


		};
		System.out.println(isprime.test(7));*/
		/*Predicate<Integer> isprime=(i)->{
			int j;
			for( j=2;j<=i;j++) {
				if(i%j==0) {
					break;
				}				
			}
			if(i==j) {
				return true;
			}
			return false;i
		};
		System.out.println(isprime.test(77));*/
		Predicate<Integer> isprime=(i)->{
			if(i<=1) return false;
			for(int j=2;j<=Math.sqrt(i);j++) {
				if(i%j==0)  return false;
			}
			return true;


		};	
		System.out.println(isprime.test(22));

	}

}
