package PolymorphishmProject;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Car Rental Project
	class Car{
		private String CarId;
		private String brand;
		private String model;
		private double BasePricePerDay;
		private boolean isavailable;
		public Car(String CarId,String brand,String model,double BasePricePerDay,boolean isavailable) {
			this.CarId=CarId;
			this.brand=brand;
			this.model=model;
			this.BasePricePerDay=BasePricePerDay;
			this.isavailable=true;
			
		}
		public String getCarId() {
			return CarId;
		}
		public String getbrand() {
			return brand;
		}
		public String getmodel() {
			return model;
		}
		//public double BasePricePerDay() {
			//return BasePricePerDay;
		//}
		public double calprice(int rentalDays) {
			return BasePricePerDay*rentalDays;
		}
		public boolean isavailable() {
			return isavailable;
		}
		public void rent() {
			isavailable=false;
		}
		public void returnCar() {
			isavailable=true;
		}
	}
	class Customer{
		private String customerId;
		private String name;
	
	public Customer(String customerId,String name) {
		this.customerId=customerId;
		this.name=name;
	}
	public String getCustomerId() {
		return customerId;
	}
	public String getname() {
		return name;
	}
	}
	class Rental{
		private Car car;
		private Customer customer;
		private int days;
		public Rental(Car car,Customer customer,int days) {
			this.car=car;
			this.customer=customer;
			this.days=days;
		}
		public Car getCar() {
			return car;
		}
		public Customer getCustomer() {
			return customer;
		}
		public int getdays() {
			return days;
		}
	}
	class CarRentalSystem{
		private List<Car> cars;
		private List<Customer> customers;
		private List<Rental> rentals;
		public CarRentalSystem() {
			cars=new ArrayList<>();
			customers = new ArrayList<>();
			rentals =new ArrayList<>();
		}
		public void addCar(Car car) {
			cars.add(car);
		}
		public void addCustomer(Customer customer) {
			customers.add(customer);
		}
		public void rentalCar(Car car,Customer customer,int days) {
			if(car.isavailable()) {
				car.rent();
				rentals.add(new Rental(car,customer,days));
			}else {
				System.out.print("car is not available for rent");
			}
		}
		public void returnCar(Car car) {
			car.returnCar();
			Rental RentalToRemove=null;
			for(Rental rental:rentals) {
				if(rental.getCar()==car) {
					 RentalToRemove=rental;
					 break;
				}
			}
			if( RentalToRemove!=null) {
				rentals.remove( RentalToRemove);
				System.out.print("car return succefully");
			}else {
				System.out.print("car was not rented");
			}
		}
		public void menu() {
			Scanner sc=new Scanner(System.in);
			while(true) {
			System.out.println("===========Car rental System=========");
			System.out.println("1. Rent a car");
			System.out.println("2. Return a car");
			System.out.println("3. Exit");
			System.out.println("Enter your choice: ");
			int ch=sc.nextInt();
			sc.nextLine();
			if(ch==1) {
				System.out.println("\n==Rent a car==\n");
				System.out.println("enter your name");
				String customername=sc.nextLine();
				System.out.println("\n Acalables car:");
				for(Car car:cars) {
					if (car.isavailable()) {
						System.out.println(car.getCarId()+" - "+car.getbrand()+"  "+car.getmodel());
					}
				}
				System.out.print("\n Enter car id you want to rent :");
				String CarId=sc.nextLine();
				System.out.print("\n Enter number of days for rental:");
				int days=sc.nextInt();
				sc.nextLine();
				Customer newCustomer = new Customer("CUS" + (customers.size() + 1), customername);

				//Customer newCustomer=new Customer(customerId:"CUS"+(customer.size()+1),customerName);
				addCustomer(newCustomer);
				Car Selectedcar=null;
				for(Car car:cars) {
					if(car.getCarId().equals(CarId)&& car.isavailable()) {
						Selectedcar=car;
						break;
					}
				}
				if(Selectedcar !=null) {
					double totalPrice=Selectedcar.calprice(days);
					System.out.print("\n == rental car information ==\n");
					System.out.println("Customer Id "+newCustomer.getCustomerId());
					System.out.println("Customer Name "+newCustomer.getname());
					System.out.println("Car "+Selectedcar.getbrand()+" "+Selectedcar.getmodel());
					System.out.println("Rental days "+days);
					System.out.printf("total price : $%.2f%n ",totalPrice);
					System.out.println("confirm renral(Y/N) : ");
					String confirm=sc.nextLine();
					if(confirm.equalsIgnoreCase("Y")){
						rentalCar(Selectedcar,newCustomer,days);
						System.out.println("\n  car rented succefully");
					}else {
						System.out.println("\n  car rented cancled");
					}
				}else {
					System.out.println("\n  invalid car selection or car not available for rent");
				}
			}else if(ch==2) {
				System.out.println("\n == Return car==\n");
				System.out.println("enter car id you want to return");
				String carId=sc.nextLine();
				Car carToReturn=null;
				for(Car car:cars) {
					if(car.getCarId().equals(carId)&&!car.isavailable()) {
						carToReturn=car;
						break;
						
					}
				}
				if(carToReturn!=null) {
					Customer customer=null;
					for(Rental rental:rentals) {
						if(rental.getCar()==carToReturn) {
							customer=rental.getCustomer();
							break;
						}
					}
					if(customer!=null) {
						returnCar(carToReturn);
						System.out.println("cae return syccefully By"+customer.getname());
					}else {
						System.out.println("car was not return or rental information is missing");
					}
				}else {
					System.out.println("invalid car id or car is not rented");
				}
			}else if(ch==3) {
				break;
			}else {
				System.out.println("invalid choice");
			}
			}
		}
		
		
	}
	public class MainCar {
	public static void main(String arr[]) {
		CarRentalSystem rentalsystem=new CarRentalSystem();
		Car car1=new Car("coo1", "Toyota", "Camry", 60.0, true);

		//Car car1=new Car(carId:"coo1",brand:"toyota",model:"carmy",BasePricePerDay:60.0);
		Car car2=new Car("coo3", "AUdi", "R8", 100.0, true);
		rentalsystem.addCar(car1);
		rentalsystem.addCar(car2);
		rentalsystem.menu();
		
	}
}
