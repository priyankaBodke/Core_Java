package java123;
//updating instance variable with same name
public class thiss_update_with_same_name {
//refer to current class object
//instance variable
		String name;
		int id;
		
		thiss_update_with_same_name(String name,int id)
		{
			
			this.name=name;
			this.id=id;
			
	
		}
		public void disp()
		{
			System.out.println("name :"+name);
			System.out.println("id :"+id);
			
		}

		
	
	public static void main(String[] args) {
		//instance variable
		thiss_update_with_same_name ob=new thiss_update_with_same_name("abc",123);
		ob.disp()	;
		}

}
