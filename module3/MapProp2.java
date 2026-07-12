package module3;

import java.util.HashMap;
import java.util.Map;

public class MapProp2 
{
	public static void main(String[] args) 
	{
	
		Map<Integer,String> m1=new HashMap<Integer,String>();
		m1.put(98767, "Varun");//add
		m1.put(98767, "Manish");//add
		m1.put(98766, "Neelam");
		m1.put(65678, "Sagar");
		m1.put(56776, "Sharda");
		m1.put(67876, "Rohit");
		m1.put(45775, "Nikhat");
		//m1.replace(98767, "Ram");
		m1.replace(98767, "Manish", "Priya");
				System.out.println("Updated M1-> "+m1);
	}
}
