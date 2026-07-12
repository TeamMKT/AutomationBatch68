package moudul2.prograns;
public class StringProblem2 
{
	public static void main(String[] args) 
	{
		String a="Automation";//String Pool Area
		String b=new String("Automation");	//Heap Memory
	
		String c=new String("Automation");	//Heap Memory

		
		
		boolean b1=	b.equals(c);
		System.out.println(b1);
		
		boolean b2=	b==c;
		System.out.println(b2);
	}
}
