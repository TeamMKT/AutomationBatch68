package moudul2.prograns;
import java.lang.IndexOutOfBoundsException;
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListMethods6 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList<Integer>();
		a1.add(9856);
		a1.add(1233);
		a1.add(9223);
		a1.add(5463);
		a1.add(5463);
		a1.add(8756);
		System.out.println(a1);

	/*	Collections.sort(a1);
		System.out.println(a1);
		Collections.reverse(a1);
	*/
		
		System.out.println(Collections.max(a1));
		System.out.println(Collections.min(a1));
		
		System.out.println(Collections.frequency(a1, 5463));

	}
}
