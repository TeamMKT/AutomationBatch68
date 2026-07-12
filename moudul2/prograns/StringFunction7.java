package moudul2.prograns;

public class StringFunction7 
{
	public static void main(String[] args) 
	{
		String a="NPS";
		//To Check if the school name starts with N
		boolean b1=	a.matches("N(.*)");
		System.out.println(b1);
		//To Check if the school name starts with S
		boolean b2=	a.matches("(.*)S");
		System.out.println(b2);
		
		String b="https://www.google.com/gmail/account-new-creation";
		
		boolean b3=	b.matches("(.*)gmail(.*)");
System.out.println(b3);

String c="https://www.amazon.in/cart/smart-wagon?newItems=4be3dd6d-9aac-4d9a-b5a6-2aa57d39a2a5,1&ref_=sw_refresh";
			
boolean b4=	c.matches("(.*)cart(.*)");
System.out.println(b4);

	}
}
