package moudul2.prograns;

import java.util.HashSet;
import java.util.Set;

public class SetProp 
{
	public static void main(String[] args) 
	{
		Set<Integer> ids=	new HashSet<Integer>();
		ids.add(1233);
		ids.add(1212);
		ids.add(9876);
		ids.add(7658);
		ids.add(5555);
		System.out.println(ids);

		Set<String> subjectName=	new HashSet<String>();
		subjectName.add("English");//hashCode
		subjectName.add("Maths");
		subjectName.add("Physics");
		subjectName.add("Chemestry");
		subjectName.add("Biology");//84
		subjectName.add("English");
		subjectName.add(null);
		subjectName.add(null);

		System.out.println(subjectName);


			
			
			
	}
}
