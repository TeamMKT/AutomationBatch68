package moudul2.prograns;

import java.util.Arrays;

public class ToCharArrayProblem 
{
	public static void main(String[] args) 
	{
		String a="auto";
		
		char [] c1=	a.toCharArray();
		//[a,u,t,o]
		
		System.out.println(c1[0]);
		System.out.println(c1[1]);
		System.out.println(c1[2]);
		System.out.println(c1[3]);

		System.out.println(Arrays.toString(c1));
		
	}
}
