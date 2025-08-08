package PredicateExamp;

import java.util.function.Predicate;

public class PredicateCustome {

	public static void main(String[] args) {
		/*Car cr=new Car("Audi",500000);
		Predicate<Car> isexpensive=new Predicate<Car>() {

			@Override
			public boolean test(Car car) {
				if(car.price>400000)
				{
					return true;
				}
				return false;
			}
			
		};
		System.out.println(isexpensive.test(cr));*/
		Car cr=new Car("Audi",500000);
		Predicate<Car> isexpensive=(car)->{
			if(car.price>400000)
				return true;
			else 
				return false;
		};
		System.out.println(isexpensive.test(cr));

	}
}
class Car{
	String name;
	int price;
	public Car(String name,int price) {
		this.name=name;
		this.price=price;	
	}
}
