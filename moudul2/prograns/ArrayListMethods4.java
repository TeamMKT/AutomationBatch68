package moudul2.prograns;

import java.util.ArrayList;

public class ArrayListMethods4 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("Shipla");
		a1.add("Sagar");
		a1.add("Rohini");
		a1.add("Rohit");
		a1.add(0, "Priyanka");
		System.out.println(a1);
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Ram");
		a2.add("Bheem");
		a2.add("Arjun");
		a2.add("Shweta");
		a2.add("Anjali");
		System.out.println(a2);
		a1.addAll(0,a2);
		System.out.println(a1);
		
	}
}
