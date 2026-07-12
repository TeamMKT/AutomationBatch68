package module3;

import java.util.HashMap;
import java.util.Map;

public class MapProp3 
{
	public static void main(String[] args) 
	{
	
		Map<Integer,String> m1=new HashMap<Integer,String>();
		m1.put(98767, "Ram");//add
		m1.put(98766, "Neelam");
		m1.put(65678, "Sagar");
		m1.put(56776, "Sharda");
		m1.put(67876, "Rohit");
		m1.put(45775, "Nikhat");
		m1.putIfAbsent(67876, "Sita");
		System.out.println(m1);
		boolean b5=m1.isEmpty();
		System.out.println(b5);
		String s=	m1.get(98766);
		System.out.println(s);
		boolean b1=	m1.containsKey(876543456);
		System.out.println(b1);
		boolean b2=	m1.containsValue("Vipul");
		System.out.println(b2);
		
		
		m1.remove(56776);
		m1.remove(65678, "Sagar");
		System.out.println("Updated M1-> "+m1);
	}
}
