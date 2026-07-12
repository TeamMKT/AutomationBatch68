package module3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ListProp 
{
	public static void main(String[] args) 
	{
	
		List<String> l1=new ArrayList<String>();
		l1.add("Aditya");
		l1.add("Zohar");
		l1.add("Gopal");
		l1.add("Heena");
		l1.add("Ajay");
		l1.add("Heena");

		System.out.println(l1);
		
		Set<String> s1=new HashSet<String>(l1);

		System.out.println(s1);
//it will not follow indexing
	//it will not maintain the inseertion order
		//hashcode values
		//Uniques
		//singel null
	}
}
