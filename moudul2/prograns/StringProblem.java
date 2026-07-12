package moudul2.prograns;
public class StringProblem 
{
	public static void main(String[] args) 
	{
		String a="Automation";//String Pool Area
		String b=new String("Automation");	//Heap Memory
		/*
		 * Object Creation
		 * Instance Variable
		 * Array-int []i=new int[4];
		 */
		String c="Automation";//String Pool Area

		boolean b1=	a.equals(b);
		System.out.println(b1);
		
		boolean b2=	a==b;
		System.out.println(b2);
		
		
		boolean b3=	a.equals(c);
		System.out.println(b3);
		
		boolean b4=	a==c;
		System.out.println(b4);
		
		
	}
}
