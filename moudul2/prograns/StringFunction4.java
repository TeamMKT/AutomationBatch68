package moudul2.prograns;

public class StringFunction4 
{
	public static void main(String[] args) 
	{
		String a="automation";
		boolean b1=	a.equals("automation");
		System.out.println(b1);
		
		boolean b2=	a.equals("Automation");
		System.out.println(b2);
		
		boolean b3=	a.equalsIgnoreCase("AutoMation");
		System.out.println(b3);
		String b="Ram Kumar Tiwari";
		
		boolean b4=	b.contains("Tiwari");
		System.out.println(b4);
		
		boolean b5=	a.isEmpty();
		System.out.println(b5);
		
		
	}
}