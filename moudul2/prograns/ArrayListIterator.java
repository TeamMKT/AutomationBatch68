package moudul2.prograns;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ArrayListIterator 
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
	
		Iterator<String> i1=	a1.iterator();
		System.out.println("Iteration using Iterator in forward Direction:");
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
		
		ListIterator<String> i2=	a1.listIterator();
		System.out.println("Iteration using ListIterator in forward Direction:");
		while(i2.hasNext())
		{
			System.out.println(i2.next());
		}
		System.out.println("Iteration using ListIterator in backword Direction:");
		while(i2.hasPrevious())
		{
			System.out.println(i2.previous());
		}
	}
}
