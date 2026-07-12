package moudul2.prograns;

import java.util.ArrayList;

public class ArrayListMethods3 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("Shipla");
		a1.add("Sagar");
		a1.add("Manish");
		a1.add("Shanu");
		a1.add("Rohini");
		a1.add("Rohit");
		a1.add("Priyanka");
		System.out.println(a1);
		a1.remove(2);
		System.out.println(a1);
		a1.remove("Shanu");
		System.out.println(a1);
		
		boolean b3=		a1.contains("Shiva");
		System.out.println(b3);
		//	a1.clear();
		System.out.println(a1);
		boolean b1=	a1.isEmpty();
		System.out.println(b1);
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("Ram");
		a2.add("Bheem");
		a2.add("Arjun");
		a2.add("Shweta");
		a2.add("Anjali");
		System.out.println(a2);
		a1.addAll(0,a2);
		System.out.println(a1);
		
		boolean b4=	a1.containsAll(a2);
			System.out.println(b4);
		a1.removeAll(a2);
		System.out.println("Removing entore a2 from a1"+a1);
			
	}
}
