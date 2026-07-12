package module3;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class MapProp4 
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
		
		Set<Integer> s1=	m1.keySet();//Iterate all the keys
		Collection<String> v1=	m1.values();//iterate al the values
		
		Set<Entry<Integer, String>> s2=	m1.entrySet();//the pair of values
		System.out.println("Iterating all the keys using KeySet:");

		///for each loop
		for( Integer i1          : m1.keySet()          )
		{
			System.out.println(i1);
		}
		System.out.println("Iterating all the Values using values():");
		for(String s6         : m1.values()        )
		{
			System.out.println(s6);
		}
		System.out.println("Iterating all the Pair of values using ENTRySet:");
		for(Entry<Integer, String> k1:m1.entrySet())
		{
			System.out.println(k1);
		}
        Map<Character,Character> m2=new HashMap<Character,Character>();					
        m2.put('A', 'a');
        m2.put('B', 'b');
        m2.put('C', 'c');
System.out.println(m2);
        
        
	}
}
