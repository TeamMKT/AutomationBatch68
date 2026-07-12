package moudul2.prograns;

import java.util.Arrays;

public class StringSplitMethod 
{
	public static void main(String[] args) 
	{
		String a="My Name is Anurag";
		//[M,y, ,N,a,m,e, ,i,s, ,R,a,m]-> To get this use ToCharArray
		String []s1=	a.split(" ");
		
		System.out.println(Arrays.toString(s1));
		
String []s2=	a.split(" ",3);
		
		System.out.println(Arrays.toString(s2));
		
		
		
	}
}
