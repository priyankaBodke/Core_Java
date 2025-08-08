package Collection;

import java.util.ArrayList;

class xyz
{
private int id; 
private String name;
xyz(String name,int id)
{
	
	this.name = name;
	this.id = id;
	
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
}
public class encapsulation_arraylist {
	public static void main(String arr[]) {
	ArrayList<xyz>xy=new ArrayList<xyz>();
	xy.add(new xyz("priya",12));
	for(int i=0;i<xy.size();i++)
	{
		System.out.println(xy.get(i).getName()+"\t"+xy.get(i).getId());
	}
	
	}
}
