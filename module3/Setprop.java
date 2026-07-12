package module3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Setprop 
{
	public static void main(String[] args) 
	{
	
		Set<String> l1=new HashSet<String>();
		l1.add("Aditya");
		l1.add("Zohar");
		l1.add("Gopal");
		l1.add("Heena");
		l1.add("Ajay");
		l1.add("Ajay");

		System.out.println(l1);
		

		List<String> l2=		new ArrayList<String>(l1);
		System.out.println(l2);
		l2.add("Ajay");
		System.out.println(l2);

		//it will  follow indexing
	//it will  maintain the inseertion order
		//duplicates
		//Any number of null values
	}
}
