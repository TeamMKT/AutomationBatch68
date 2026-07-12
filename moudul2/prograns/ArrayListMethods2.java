package moudul2.prograns;

import java.util.ArrayList;

public class ArrayListMethods2 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("Shipla");
		a1.add("Priyanka");
		a1.add("Sagar");
		a1.add("Rohini");
		a1.add("Rohit");
		System.out.println(a1);
		
		System.out.println(a1.get(2));
		ArrayList<Character> initial=new ArrayList<Character>();
		initial.add('A');
		initial.add('W');
		initial.add('P');
		initial.add('K');
		initial.add('H');
		System.out.println(initial);
		ArrayList<Double> salary=new ArrayList<Double>();
		salary.add(12.1);
		salary.add(10.9);
		salary.add(12.3);
		salary.add(12.6);
		salary.add(13.8);
		System.out.println(salary);
	}
}
