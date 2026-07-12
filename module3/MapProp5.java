package module3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapProp5 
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
		
		
		Set<Entry<Integer, String>> s2=	m1.entrySet();//the pair of values

        System.out.println("Iteration using Iterator:");
		Iterator<Entry<Integer, String>> j1=		s2.iterator();
		while(j1.hasNext())
		{
			System.out.println(j1.next());		}
		
	}
}
